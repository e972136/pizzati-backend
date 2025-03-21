package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.dao.InformacionPedido;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import net.sf.jasperreports.engine.JRException;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public interface FacturaService {
    List<Factura> findAll(int cia);
    Factura findById(long facturaId);
    Factura findBynumerofactura(String numeroFactura, int cia);

    List<FacturaResponse> findAllByIdClienteOrderByFechafacturaDesc(Long idCliente);

    List<Factura> findAllForSales(int cia);

    Factura findFacturaId(long id);

    List<FacturaDetalleResponse> findDetalleFactura(long idFactura);

    ArrayList<String> guardarFactura(ArrayList<FacturaDetalleResponse> carrito, InformacionPedido detalleFinal, Integer cia);
    List<VistaFacturasPendientes> findAllByIdcliente(int idcliente);

    String exportReport(String reportFormat, long idFactura,  int cia) throws FileNotFoundException, JRException;

    List<Factura> findAllByIdIn(List<Long> facturasId);
}
