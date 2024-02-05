package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.AppRecibosDetalle;
import com.pizzati.clientes.repository.AppRecibosDetalleRepository;
import com.pizzati.clientes.services.AppRecibosDetalleService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class AppRecibosDetalleServiceImpl implements AppRecibosDetalleService {
    private final AppRecibosDetalleRepository appRecibosDetalleRepository;

    public AppRecibosDetalleServiceImpl(AppRecibosDetalleRepository appRecibosDetalleRepository) {
        this.appRecibosDetalleRepository = appRecibosDetalleRepository;
    }


    @Override
    public int guardar(List<AppRecibosDetalle> appRecibosDetalle) {
        if(!appRecibosDetalleRepository.saveAll(appRecibosDetalle).isEmpty()){
            return 1;
        }else{
            return 0;
        }
    }
}
