package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.repository.FacturaDetalleRepository;
import com.pizzati.clientes.repository.FacturaRepository;
import com.pizzati.clientes.repository.ProductoRepository;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;

    private final ProductoRepository productoRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository, FacturaDetalleRepository facturaDetalleRepository, ProductoRepository productoRepository) {
        this.facturaRepository = facturaRepository;
        this.facturaDetalleRepository = facturaDetalleRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Factura> findAll(int cia) {
        return facturaRepository.findAllByCia(cia);
    }

    @Override
    public Factura findById(int facturaId, int cia) {
        return facturaRepository.findByIdAndCia(facturaId,cia).get();
    }

    @Override
    public Factura findBynumerofactura(String numeroFactura, int cia) {
        return null;
    }

    @Override
    public List<FacturaResponse> findAllByIdClienteOrderByFechafacturaDesc(Long idCliente) {
        Clientes clientes = new Clientes();
        clientes.setId(idCliente);
        List<Factura> facturas = facturaRepository.findAllByClienteOrderByFechafacturaDesc(clientes);

        List<FacturaResponse> list = facturas.stream().map(f -> FacturaResponse.builder()
                .id(f.getId())
                .numeroFactura(f.getNumeroFactura())
//                .idcliente(f.getCliente())
                .total(f.getTotal())
                .saldo(f.getSaldo())
                .fechafactura(f.getFechafactura())
                .build()
        ).toList();
        return list;
    }

    @Override
    public List<Factura> findAllForSales(int cia) {
        return facturaRepository.findAllByCiaOrderByIdDesc(cia);
    }

    @Override
    public Factura findFacturaId(long id) {
        return facturaRepository.findById(id).orElse(null);
    }

    @Override
    public List<FacturaDetalleResponse> findDetalleFactura(long idFactura) {
        return facturaDetalleRepository.findByIdFactura(idFactura).stream().map(FacturaDetalleResponse::fromEntity).toList();
    }

    @Override
    public Producto getProducto(String codigo) {
        return productoRepository.findByCodigo(codigo).orElse(null);
    }
}
