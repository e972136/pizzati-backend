package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.EmpresaEnvio;
import com.pizzati.clientes.repository.EmpresaEnvioRepository;
import com.pizzati.clientes.services.EmpresaEnvioService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmpresaEnvioServiceImpl implements EmpresaEnvioService {
    private final EmpresaEnvioRepository empresaEnvioRepository;

    public EmpresaEnvioServiceImpl(EmpresaEnvioRepository empresaEnvioRepository) {
        this.empresaEnvioRepository = empresaEnvioRepository;
    }

    @Override
    public List<EmpresaEnvio> findAllByCia(int cia) {
        return empresaEnvioRepository.findAllByCia(cia);
    }
}
