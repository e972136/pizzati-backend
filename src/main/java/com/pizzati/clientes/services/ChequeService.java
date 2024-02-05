package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.dao.ChequeResponse;

import java.util.List;

public interface ChequeService {
    List<ChequeResponse> findCheques(int cia, int cuenta);
}
