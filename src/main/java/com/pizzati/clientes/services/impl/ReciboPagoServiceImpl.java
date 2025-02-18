package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.repository.ReciboPagoRepository;
import com.pizzati.clientes.services.ReciboPagoService;
import org.springframework.stereotype.Service;

@Service
public class ReciboPagoServiceImpl implements ReciboPagoService {

    private final ReciboPagoRepository reciboPagoRepository;

    public ReciboPagoServiceImpl(ReciboPagoRepository reciboPagoRepository) {
        this.reciboPagoRepository = reciboPagoRepository;
    }

    @Override
    public int getSiguienteRecibo(int cia) {
        return reciboPagoRepository.obtenerSiguienteRecibo(cia);
    }
}
