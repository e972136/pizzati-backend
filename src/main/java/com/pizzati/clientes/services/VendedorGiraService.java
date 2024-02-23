package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.VendedorGira;
import com.pizzati.clientes.entity.dao.BancoResponse;
import com.pizzati.clientes.entity.dao.VendedorGiraResponse;

import java.util.List;

public interface VendedorGiraService {
    List<VendedorGiraResponse> findAllByCiaAndIdvendedor(int cia, int idvendedor);
}
