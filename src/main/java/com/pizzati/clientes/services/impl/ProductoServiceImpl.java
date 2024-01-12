package com.pizzati.clientes.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.Categoria;
import com.pizzati.clientes.entity.Marca;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.Subcategoria;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.ProductoRepository;
import com.pizzati.clientes.repository.VistaProductosDisponiblesRepository;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional

public class ProductoServiceImpl implements ProductoService {

    ObjectMapper objectMapper = new ObjectMapper();

    private final ProductoRepository productoRepository;
    private final VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository;


    public ProductoServiceImpl(ProductoRepository productoRepository, VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository) {
        this.productoRepository = productoRepository;
        this.vistaProductosDisponiblesRepository = vistaProductosDisponiblesRepository;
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
}
