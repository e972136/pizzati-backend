package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.ReciboPagoDetalle;

import java.util.List;

public interface ReciboPagoDetalleService {
    List<ReciboPagoDetalle> findAllByIdFactura(int idFactura);

    List<ReciboPagoDetalle> findAllByIdRecibo(List<Integer> listRecibos);
}
