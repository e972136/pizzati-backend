package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaRecibos;
import com.pizzati.clientes.repository.VistaReciboRepository;
import com.pizzati.clientes.services.VistaReciboService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VistaReciboServiceImpl implements VistaReciboService {
    private final VistaReciboRepository vistaReciboRepository;

    public VistaReciboServiceImpl(VistaReciboRepository vistaReciboRepository) {
        this.vistaReciboRepository = vistaReciboRepository;
    }

    @Override
    public List<VistaRecibos> findAllByCiaAndIdfactura(int cia, int idfactura) {
        return vistaReciboRepository.findAllByCiaAndIdfactura(cia,idfactura);
    }
}
