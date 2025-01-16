package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaPedidosChequeo;
import com.pizzati.clientes.repository.VistaPedidosChequeoRepository;
import com.pizzati.clientes.services.VistaPedidosChequeoService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VistaPedidosChequeoServiceImpl implements VistaPedidosChequeoService {
    private final VistaPedidosChequeoRepository vistaPedidosChequeoRepository;

    public VistaPedidosChequeoServiceImpl(VistaPedidosChequeoRepository vistaPedidosChequeoRepository) {
        this.vistaPedidosChequeoRepository = vistaPedidosChequeoRepository;
    }

    @Override
    public List<VistaPedidosChequeo> findAllByIdordenAndCia(int id, int cia) {
        return vistaPedidosChequeoRepository.findAllByIdordenAndCia(id,cia);
    }
}
