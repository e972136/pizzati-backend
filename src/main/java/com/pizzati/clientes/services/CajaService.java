package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Caja;
import com.pizzati.clientes.entity.CajaTransacciones;

import java.math.BigDecimal;
import java.util.List;

public interface CajaService {
    List<Caja> findAllByIdusuarioAndCiaAndEstado(int idusuario, int cia, int estado);
    int abrirCaja(Caja caja);
    Caja cerrarCaja(int id, BigDecimal valorFinal);

}
