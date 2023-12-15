package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.services.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository repository;

    public CompanyServiceImpl(CompanyRepository repository) {
        this.repository = repository;
    }

    @Override
    public Company findById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Company> findAll() {
        return repository.findAll();
    }
}
