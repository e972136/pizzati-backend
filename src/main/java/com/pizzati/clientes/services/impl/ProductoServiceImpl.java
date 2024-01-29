package com.pizzati.clientes.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioDAO;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.dao.ReporteCatalogoProducto;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.AjusteInventarioDetalleRepository;
import com.pizzati.clientes.repository.AjusteInventarioRepository;
import com.pizzati.clientes.repository.ProductoRepository;
import com.pizzati.clientes.repository.VistaProductosDisponiblesRepository;
import com.pizzati.clientes.services.ProductoService;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.transaction.Transactional;
import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional

public class ProductoServiceImpl implements ProductoService {

    ObjectMapper objectMapper = new ObjectMapper();

    private final ProductoRepository productoRepository;
    private final VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository;
    private final AjusteInventarioRepository ajusteInventarioRepository;
    private final AjusteInventarioDetalleRepository ajusteInventarioDetalleRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository, AjusteInventarioRepository ajusteInventarioRepository, AjusteInventarioDetalleRepository ajusteInventarioDetalleRepository) {
        this.productoRepository = productoRepository;
        this.vistaProductosDisponiblesRepository = vistaProductosDisponiblesRepository;
        this.ajusteInventarioRepository = ajusteInventarioRepository;
        this.ajusteInventarioDetalleRepository = ajusteInventarioDetalleRepository;
    }

    @Override
    public ProductoResponse findById(int id) {
        Producto productoBD = productoRepository.findById(id).orElse(null);
        if (productoBD == null) {
            return null;
        }
        System.err.println(productoBD);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ProductoResponse productoResponse = null;
        try {
            productoResponse = objectMapper.readValue(objectMapper.writeValueAsString(productoBD), ProductoResponse.class);

            Marca idMarca = productoBD.getMarca();
            productoResponse.setNombreMarca(idMarca.getNombreMarca());

            Categoria categoria = productoBD.getCategoria();
            productoResponse.setNombreCategoria(categoria.getNombreCategoria());

            Subcategoria subcategoria = productoBD.getSubcategoria();
            productoResponse.setNombreSubcategoria(subcategoria.getNombreSubCategoria());

        } catch (JsonProcessingException e) {
            System.out.println("fallo cambio");
            System.err.println(e.getMessage());
        }
        return productoResponse;
    }

    @Override
    public List<Producto> productosByCia(int cia) {
        List<Producto> productos = productoRepository.findAllByCia(cia);
        return productos;
    }

    @Override
    public List<ProductoResponse> obtenerproductosResponse(int cia) {
        List<Producto> obtener = productoRepository.findAllByCia(cia);
        @SuppressWarnings("LombokBuilder") List<ProductoResponse> pr= obtener.stream().map(act -> ProductoResponse.builder()
                .codigo(act.getCodigo())
                .descripcion(act.getDescripcion())
                .precio1(act.getPrecio1())
                .precio2(act.getPrecio2())
                .precio3(act.getPrecio3())
                .precio4(act.getPrecio4())
                .precio5(act.getPrecio5())
                .existencia(act.getExistencia())
                .reserva(act.getReserva()).build()
        ).toList();

        return pr;
    }


    @Override
    public Producto update(int id, Producto producto) {
        Producto productoBD = productoRepository.findById(id).orElse(null);

        return productoBD;
    }

    @Override
    public Integer reservarProducto(int idproducto, BigDecimal re, int cia) {

        return productoRepository.reservarProducto(idproducto, re, cia);
    }

    @Override
    public List<VistaProductosDisponibles> findAllByCia(int cia) {
        return vistaProductosDisponiblesRepository.findAllByCia(cia);
    }

    @Override
    public Producto getProducto(String codigo, int cia) {

        return productoRepository.findByCodigoAndCia(codigo, cia).orElse(null);
    }

    @Override
    public Page<VistaProductosDisponibles> findAllByCia(int cia, Pageable page) {
        return vistaProductosDisponiblesRepository.findAllByCiaOrderByDescripcion(cia,page);
    }

    @Override
    public Page<VistaProductosDisponibles> findAllByCiaBusqueda(Integer cia, String busqueda, Pageable page) {

        return vistaProductosDisponiblesRepository.findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(cia,busqueda,cia,busqueda,page);
    }

    @Override
    public void generarReporte(String format) throws FileNotFoundException, JRException {
        List<ReporteCatalogoProducto> list = productoRepository.findAll().stream().map(s -> new ReporteCatalogoProducto(s.getId(), s.getCodigo(), s.getDescripcion())).toList();
        System.out.println("tiene "+list.size());
        String path="C:\\patito\\";

        File file = ResourceUtils.getFile("classpath:reportesencillo.jrxml");

        JasperReport jr= JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds= new JRBeanCollectionDataSource(list);
        Map<String,Object> p=new HashMap<>();
//        byte[] logo =companyRepository.findById(cia).get().getImg();
//        p.put("img", new ByteArrayInputStream(logo));

        JasperPrint jasperPrint= JasperFillManager.fillReport(jr, p, ds);

        if(format.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperPrint,path+"\\clientes.html");
        }
        if(format.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperPrint,path+"\\clientes.pdf");
        }


    }

    @Override
    public List<AjusteEntradaInventarioDAO> findAllajusteEntradaInventario() {

        List<AjusteEntradaInventarioDAO> respuesta = ajusteInventarioRepository.findAll()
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

        return respuesta;
    }
}
