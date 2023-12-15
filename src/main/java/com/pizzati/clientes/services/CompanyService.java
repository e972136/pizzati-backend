package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Company;

import java.util.List;

public interface CompanyService {
    Company findById(int id);

    List<Company> findAll();
}
