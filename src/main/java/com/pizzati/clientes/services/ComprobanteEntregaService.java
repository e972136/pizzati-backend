package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.ComprobanteEntrega;
import com.pizzati.clientes.entity.ComprobanteEntregaDetalle;

import java.util.List;

public interface ComprobanteEntregaService {
    ComprobanteEntrega findByFacturaid(int id);
    Integer guardarComprobante(ComprobanteEntrega comprobanteEntrega);
    Integer guardarComprobanteDetalle(ComprobanteEntrega comprobanteEntrega, List<ComprobanteEntregaDetalle> ComprobanteEntregaDetalleList);
}