package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.ReciboPagoDetalle;
import com.pizzati.clientes.repository.ReciboPagoDetalleRepository;
import com.pizzati.clientes.services.ReciboPagoDetalleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReciboPagoDetalleServiceImpl implements ReciboPagoDetalleService {

    private final ReciboPagoDetalleRepository reciboPagoDetalleRepository;

    public ReciboPagoDetalleServiceImpl(ReciboPagoDetalleRepository reciboPagoDetalleRepository) {
        this.reciboPagoDetalleRepository = reciboPagoDetalleRepository;
    }

    @Override
    public List<ReciboPagoDetalle> findAllByIdFactura(int idFactura) {
        return reciboPagoDetalleRepository.findAllByIdFactura(idFactura);
    }

    @Override
    public List<ReciboPagoDetalle> findAllByIdRecibo(List<Integer> listRecibos) {
        return reciboPagoDetalleRepository.findAllByIdReciboIn(listRecibos);
    }
}
