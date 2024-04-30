package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.AjusteInventario;
import com.pizzati.clientes.entity.AjusteInventarioDetalle;
import com.pizzati.clientes.entity.Kardex;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioDAO;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioRequest;
import com.pizzati.clientes.repository.AjusteInventarioDetalleRepository;
import com.pizzati.clientes.repository.AjusteInventarioRepository;
import com.pizzati.clientes.repository.KardexRepository;
import com.pizzati.clientes.repository.ProductoRepository;
import com.pizzati.clientes.services.InventarioService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static java.util.Objects.isNull;
import org.slf4j.LoggerFactory;
@Service
public class InventarioServiceImpl implements InventarioService {

    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

    enum TIPO_AJUSTE{
        ENTRADA(2),//7
        SALIDA(1);//6
        private final int v;
        TIPO_AJUSTE(int v) {
            this.v = v;
        }
        public int getV(){
         return v;
        }
    }

    enum TIPO_DOCUMENTO{
        ORDEN_COMPRA(1,1),
        FACTURA(2,-1),
        ANULACION_FACTURA(3,1),
        NOTA_CREDITO(4,1),
        ANULACION_NOTA_CREDITO(5,-1),
        SALIDA(6,-1),
        ENTRADA(7,1);
        private final int v;
        private final int c;

        TIPO_DOCUMENTO(int v, int c){
            this.v = v;
            this.c = c;
        }
    }


    private final AjusteInventarioRepository ajusteInventarioRepository;
    private final AjusteInventarioDetalleRepository ajusteInventarioDetalleRepository;

    private final ProductoRepository productoRepository;

    private final KardexRepository kardexRepository;

    public InventarioServiceImpl(AjusteInventarioRepository ajusteInventarioRepository, AjusteInventarioDetalleRepository ajusteInventarioDetalleRepository, ProductoRepository productoRepository, KardexRepository kardexRepository) {
        this.ajusteInventarioRepository = ajusteInventarioRepository;
        this.ajusteInventarioDetalleRepository = ajusteInventarioDetalleRepository;
        this.productoRepository = productoRepository;
        this.kardexRepository = kardexRepository;
    }

    @Override
    public List<AjusteEntradaInventarioDAO> findAllajusteEntradaInventario(Integer tipoAjuste) {

        List<AjusteInventario> all = null;

        if(tipoAjuste==0){
            all = ajusteInventarioRepository.findAll();
        }else{
            all = ajusteInventarioRepository.findAllByTipo(tipoAjuste);
        }

        return all
                .stream()
                .map(a -> {
                    List<AjusteEntradaInventarioDAO.AjusteEntradaInventarioDetalleDAO> list = ajusteInventarioDetalleRepository.findAllByajusteid(a.getId()).stream().map(d ->
                            new AjusteEntradaInventarioDAO.AjusteEntradaInventarioDetalleDAO(
                                    d.getId(),
                                    d.getIdProducto(),
                                    d.getCantidad(),
                                    d.getCreatedAt(),
                                    d.getCosto(),
                                    d.getP1(),
                                    d.getCia(),
                                    d.getEstado()

                            )).toList();
                    return new AjusteEntradaInventarioDAO(
                            a.getId(),
                            a.getNDocumento(),
                            a.getTipo(),
                            a.getCreatedAt(),
                            a.getTotalCosto(),
                            a.getCia(),
                            a.getUsuarioid(),
                            a.getEstado(),
                            a.getObservacion(),
                            list
                    );
                }).toList();

    }

    @Override
    @Transactional
    public AjusteEntradaInventarioDAO setAjusteEntradaInventario(AjusteEntradaInventarioRequest ajusteEntradaInventarioRequest ) {

        TIPO_AJUSTE tipoAjuste;
        TIPO_DOCUMENTO tipoDocumento;

        switch (ajusteEntradaInventarioRequest.tipoAjuste()){
            case 1:
            {
                tipoAjuste = TIPO_AJUSTE.SALIDA;
                tipoDocumento = TIPO_DOCUMENTO.SALIDA;
                break;
            }
            case 2:
            {
                tipoAjuste = TIPO_AJUSTE.ENTRADA;
                tipoDocumento = TIPO_DOCUMENTO.ENTRADA;
                break;
            }
            default:
                return null;
        }

        List<AjusteEntradaInventarioRequest.AjusteEntradaInventarioDetalleRequest> detalle = ajusteEntradaInventarioRequest.detalle();

        BigDecimal costoTotal = detalle.stream().map(a -> a.costo()).reduce(BigDecimal.ZERO, (s, e) -> s.add(e));

        Long siguiente = ajusteInventarioRepository.findNextNumeroDocumento(tipoAjuste.v, ajusteEntradaInventarioRequest.cia());
        if(isNull(siguiente)){
            siguiente = 1L;
        }else{
            siguiente++;
        }
        AjusteInventario ajusteInventario = new AjusteInventario(
                null,
                siguiente+"",
                tipoAjuste.v,
                new Date(),
                costoTotal,
                ajusteEntradaInventarioRequest.cia(),
                ajusteEntradaInventarioRequest.usuarioid(),
                1,
                ajusteEntradaInventarioRequest.observacion()
        );

        ajusteInventario = ajusteInventarioRepository.save(ajusteInventario);
        AjusteInventario finalAjusteInventario = ajusteInventario;

        List<AjusteInventarioDetalle> list = detalle.stream().map(e -> new AjusteInventarioDetalle(
                        null,
                finalAjusteInventario.getId(),
                        e.idProducto(),
                        e.cantidad(),
                        new Date(),
                        e.costo(),
                        e.p1(),
                finalAjusteInventario.getCia(),
                        1,
                e.obs()
                )
        ).toList();

        List<AjusteInventarioDetalle> ajusteInventarioDetalles = ajusteInventarioDetalleRepository.saveAll(list);

        //actualizar productos
        List<Kardex> kardexAIngresar = new ArrayList<>();

        int finalSiguiente = siguiente.intValue();
        ajusteInventarioDetalles.forEach(p->{

            try{
                Producto producto = productoRepository.findById(p.getIdProducto()).get();
                kardexAIngresar.add(
                        new Kardex(
                                null,
                                LocalDateTime.now(),
                                finalAjusteInventario.getId(),
                                tipoDocumento.v,
                                BigDecimal.valueOf(producto.getExistencia()),
                                BigDecimal.valueOf(p.getCantidad()*tipoDocumento.c),
                                BigDecimal.valueOf(producto.getExistencia()+(p.getCantidad()*tipoDocumento.c)),
                                new Producto(p.getIdProducto()),
                                producto.getCia(),
                                ajusteEntradaInventarioRequest.usuarioid(),
                                1)
                );
                productoRepository.ingresarProducto(p.getCantidad()*tipoDocumento.c, p.getIdProducto());
            }catch (Exception e){
                log.infoRed(e.getMessage());
            }
        });

        kardexRepository.saveAll(kardexAIngresar);



        List<AjusteEntradaInventarioDAO.AjusteEntradaInventarioDetalleDAO> list1 = ajusteInventarioDetalles.stream().map(d ->
                new AjusteEntradaInventarioDAO.AjusteEntradaInventarioDetalleDAO(
                        d.getId(),
                        d.getIdProducto(),
                        d.getCantidad(),
                        d.getCreatedAt(),
                        d.getCosto(),
                        d.getP1(),
                        d.getCia(),
                        d.getEstado()

                )).toList();
        return new AjusteEntradaInventarioDAO(
                ajusteInventario.getId(),
                ajusteInventario.getNDocumento(),
                ajusteInventario.getTipo(),
                ajusteInventario.getCreatedAt(),
                ajusteInventario.getTotalCosto(),
                ajusteInventario.getCia(),
                ajusteInventario.getUsuarioid(),
                ajusteInventario.getEstado(),
                ajusteInventario.getObservacion(),
                list1
        );
    }
}
