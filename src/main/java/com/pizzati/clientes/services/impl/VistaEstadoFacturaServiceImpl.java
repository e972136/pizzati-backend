package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaEstadoFactura;
import com.pizzati.clientes.repository.VistaEstadoFacturaRepository;
import com.pizzati.clientes.services.VistaEstadoFacturaService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VistaEstadoFacturaServiceImpl implements VistaEstadoFacturaService {
    private final VistaEstadoFacturaRepository vistaEstadoFacturaRepository;

    public VistaEstadoFacturaServiceImpl(VistaEstadoFacturaRepository vistaEstadoFacturaRepository) {
        this.vistaEstadoFacturaRepository = vistaEstadoFacturaRepository;
    }

    @Override
    public List<VistaEstadoFactura> findAllByOrderByFechaDesc() {
        return vistaEstadoFacturaRepository.findAllByOrderByFechaDesc().stream().filter(c-> c.getEstado()==0).toList();
    }
}
