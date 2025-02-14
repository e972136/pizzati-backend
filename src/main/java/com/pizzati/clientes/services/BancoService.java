package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Banco;
import com.pizzati.clientes.entity.dao.BancoResponse;

import java.util.List;

public interface BancoService {
    List<BancoResponse> findAllByCia(int cia);

    Banco findById(int banco);
}
