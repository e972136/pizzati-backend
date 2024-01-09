package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.CajaTransacciones;

import java.util.List;

public interface CajaTransaccionesService {
    String insertarTransaccion(CajaTransacciones cajaTransacciones);
    String contar(int id);
    List<CajaTransacciones> findAllByCajaid(int id);

}
