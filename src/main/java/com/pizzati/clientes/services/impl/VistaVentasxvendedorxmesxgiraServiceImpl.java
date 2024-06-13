package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaVentasxvendedorxmesxgira;
import com.pizzati.clientes.repository.VistaVentasxvendedoresxmesxgiraRepository;
import com.pizzati.clientes.services.VistaVentasxvendedoresxmesxgiraService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VistaVentasxvendedorxmesxgiraServiceImpl implements VistaVentasxvendedoresxmesxgiraService {
    private final VistaVentasxvendedoresxmesxgiraRepository vistaVentasxvendedoresxmesxgiraRepository;

    public VistaVentasxvendedorxmesxgiraServiceImpl(VistaVentasxvendedoresxmesxgiraRepository vistaVentasxvendedoresxmesxgiraRepository) {
        this.vistaVentasxvendedoresxmesxgiraRepository = vistaVentasxvendedoresxmesxgiraRepository;
    }

    @Override
    public VistaVentasxvendedorxmesxgira findByIdAndCia(int id, int cia) {
        return vistaVentasxvendedoresxmesxgiraRepository.findByIdAndCia(id,cia);
    }
}
