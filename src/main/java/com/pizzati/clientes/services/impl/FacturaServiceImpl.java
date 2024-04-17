package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.InformacionPedido;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import com.pizzati.clientes.repository.FacturaDetalleRepository;
import com.pizzati.clientes.repository.FacturaRepository;
import com.pizzati.clientes.repository.VistaFacturasPendientesRepository;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;
    private final VistaFacturasPendientesRepository vistaFacturasPendientesRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository, FacturaDetalleRepository facturaDetalleRepository, VistaFacturasPendientesRepository vistaFacturasPendientesRepository) {
        this.facturaRepository = facturaRepository;
        this.facturaDetalleRepository = facturaDetalleRepository;
        this.vistaFacturasPendientesRepository = vistaFacturasPendientesRepository;
    }


    @Override
    public List<Factura> findAll(int cia) {
        return facturaRepository.findAllByCia(cia);
    }

    @Override
    public Factura findById(int facturaId, int cia) {
        return facturaRepository.findByIdAndCia(facturaId, cia).get();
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

        @SuppressWarnings("LombokBuilder") List<FacturaResponse> list = facturas.stream().map(f -> FacturaResponse.builder()
                        .id(f.getId())
                        .numeroFactura(f.getNumeroFactura())
//                .idcliente(f.getCliente())
                        .total(f.getTotal())
                        .saldo(f.getSaldo())
                        .estado(f.getEstado())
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
    public ArrayList<String> guardarFactura(ArrayList<FacturaDetalleResponse> carrito, InformacionPedido detalleFinal, Integer cia) {
        BigDecimal total = carrito.stream().map(e -> new BigDecimal(e.getTotal())).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));

        Clientes clientes = new Clientes();
        clientes.setId(1L);

        Vendedor vendedor = new Vendedor();
        vendedor.setId(detalleFinal.getIdVendedor());

        BigDecimal subTotal = total.divide(new BigDecimal("1.15"),RoundingMode.HALF_DOWN).setScale(2, RoundingMode.DOWN);
        BigDecimal impuesto = total.subtract(subTotal);

        Factura factura = new Factura(
                null,
                "1",
                1,//tipo
                cia,
                clientes,
                vendedor,
                subTotal,
                impuesto,
                total,
                new Date(),
                new Date(),
                total,
                1,
                "",
                1,
                "",
                "",
                1,
                1,
                1,
                0
        );
        Factura save = facturaRepository.save(factura);
        List<FacturaDetalle> list = carrito.stream().map(e ->
                new FacturaDetalle(
                        null,
                        save.getId(),
                        new Producto(e.getIdProducto()),
                        e.getCantidad(),
                        new BigDecimal(e.getPrecioUnitario()),
                        new BigDecimal(e.getPrecioVendido()),
                        new BigDecimal(e.getPrecioUnitario()),
                        new BigDecimal(e.getTotal()),
                        new Date(),
                        1,
                        e.getObservacion(),
                        1,
                        cia
                )
        ).toList();

        facturaDetalleRepository.saveAll(list);

        return new ArrayList<>();
    }

    @Override
    public List<VistaFacturasPendientes> findAllByIdcliente(int idcliente) {
        List<VistaFacturasPendientes> vistaFacturasPendientes=new ArrayList<>();
        if(vistaFacturasPendientesRepository.findAllByIdcliente(idcliente).isEmpty())
            return vistaFacturasPendientes;
        else
           return vistaFacturasPendientesRepository.findAllByIdcliente(idcliente);
    }

}
