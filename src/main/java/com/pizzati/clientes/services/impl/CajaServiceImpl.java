package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Caja;
import com.pizzati.clientes.repository.CajaRepository;
import com.pizzati.clientes.services.CajaService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CajaServiceImpl implements CajaService {
    private final CajaRepository cajaRepository;

    public CajaServiceImpl(CajaRepository cajaRepository) {
        this.cajaRepository = cajaRepository;
    }

    @Override
    public List<Caja> findAllByIdusuarioAndCiaAndEstado(int idusuario, int cia, int estado) {
        return cajaRepository.findAllByIdusuarioAndCiaAndEstado(idusuario,cia,estado);
    }

}
