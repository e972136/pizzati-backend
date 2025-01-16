package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaFacturasComprobante;
import com.pizzati.clientes.repository.VistaFacturasComprobanteRepository;
import com.pizzati.clientes.services.VistaFacturasComprobanteService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VistaFacturasComprobanteServiceImpl implements VistaFacturasComprobanteService {
    private final VistaFacturasComprobanteRepository vistaFacturasComprobanteRepository;

    public VistaFacturasComprobanteServiceImpl(VistaFacturasComprobanteRepository vistaFacturasComprobanteRepository) {
        this.vistaFacturasComprobanteRepository = vistaFacturasComprobanteRepository;
    }

    @Override
    public List<VistaFacturasComprobante> findAllByIdfacturaAndCia(int id, int cia) {
        return vistaFacturasComprobanteRepository.findAllByIdfacturaAndCia(id,cia);
    }
}

