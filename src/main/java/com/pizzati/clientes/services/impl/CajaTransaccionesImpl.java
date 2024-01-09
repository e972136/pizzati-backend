package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.CajaTransacciones;
import com.pizzati.clientes.repository.CajaTransaccionesRepository;
import com.pizzati.clientes.services.CajaTransaccionesService;
import com.pizzati.clientes.utilities.MetodosGenerales;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CajaTransaccionesImpl implements CajaTransaccionesService {

    private final CajaTransaccionesRepository cajaTransaccionesRepository;

    public CajaTransaccionesImpl(CajaTransaccionesRepository cajaTransaccionesRepository) {
        this.cajaTransaccionesRepository = cajaTransaccionesRepository;
    }

    @Override
    public String contar(int id) {
        return null;
    }

    @Override
    public List<CajaTransacciones> findAllByCajaid(int id) {
        return null;
    }

    @Override
    public String insertarTransaccion(CajaTransacciones cajaTransacciones) {
        return "Lps. "+ MetodosGenerales.cambioFormatoAEstandar(""+cajaTransaccionesRepository.save(cajaTransacciones).getMonto());
    }
}
