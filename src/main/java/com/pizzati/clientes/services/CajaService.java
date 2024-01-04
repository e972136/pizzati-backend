package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Caja;

import java.util.List;

public interface CajaService {
    List<Caja> findAllByIdusuarioAndCiaAndEstado(int idusuario, int cia, int estado);
}
