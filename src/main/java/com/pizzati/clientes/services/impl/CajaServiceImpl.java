package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Caja;
import com.pizzati.clientes.entity.CajaTransacciones;
import com.pizzati.clientes.repository.CajaRepository;
import com.pizzati.clientes.repository.CajaTransaccionesRepository;
import com.pizzati.clientes.services.CajaService;
import com.pizzati.clientes.services.CajaTransaccionesService;
import com.pizzati.clientes.utilities.MetodosGenerales;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CajaServiceImpl implements CajaService {
    private final CajaRepository cajaRepository;
    private final CajaTransaccionesRepository cajaTransaccionesRepository;
    private final CajaTransaccionesService cajaTransaccionesService;

    public CajaServiceImpl(CajaRepository cajaRepository, CajaTransaccionesRepository cajaTransaccionesRepository, CajaTransaccionesService cajaTransaccionesService) {
        this.cajaRepository = cajaRepository;
        this.cajaTransaccionesRepository = cajaTransaccionesRepository;
        this.cajaTransaccionesService = cajaTransaccionesService;
    }

    @Override
    public List<Caja> findAllByIdusuarioAndCiaAndEstado(int idusuario, int cia, int estado) {
        return cajaRepository.findAllByIdusuarioAndCiaAndEstado(idusuario, cia, estado);
    }

    @Override
    public int abrirCaja(Caja caja) {
        return cajaRepository.save(caja).getId();
    }

    @Override
    public Caja cerrarCaja(int id, BigDecimal valorFinal) {
        Caja caja = cajaRepository.findById(id).orElse(null);
        caja.setFechacierre(LocalDateTime.now());
        caja.setValorfinal(valorFinal);
        caja.setDiferencia(caja.getValoractual().subtract(valorFinal));
        caja.setEstado(2);
        return cajaRepository.save(caja);
    }

}
