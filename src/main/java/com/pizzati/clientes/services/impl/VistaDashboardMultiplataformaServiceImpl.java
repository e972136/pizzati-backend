package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaDashboardMultiplataforma;
import com.pizzati.clientes.repository.VistaDashboardMultiplataformaRepository;
import com.pizzati.clientes.services.VistaDashboardMultiplataformaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VistaDashboardMultiplataformaServiceImpl implements VistaDashboardMultiplataformaService {
    private final VistaDashboardMultiplataformaRepository vistaDashboardMultiplataformaRepository;

    public VistaDashboardMultiplataformaServiceImpl(VistaDashboardMultiplataformaRepository vistaDashboardMultiplataformaRepository) {
        this.vistaDashboardMultiplataformaRepository = vistaDashboardMultiplataformaRepository;
    }

    @Override
    public List<VistaDashboardMultiplataforma> findAllByCia(int cia) {
        return vistaDashboardMultiplataformaRepository.findAllByCia(cia);
    }
}
