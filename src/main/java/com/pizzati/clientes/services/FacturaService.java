package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.entity.dao.FacturaResponse;

import java.util.Collection;
import java.util.List;

public interface FacturaService {
    List<Factura> findAll(int cia);
    Factura findById(int facturaId,int cia);
    Factura findBynumerofactura(String numeroFactura, int cia);

    List<FacturaResponse> findAllByIdClienteOrderByFechafacturaDesc(Long idCliente);

    List<Factura> findAllForSales(int cia);

    Factura findFacturaId(long id);

    List<FacturaDetalleResponse> findDetalleFactura(long idFactura);
}
