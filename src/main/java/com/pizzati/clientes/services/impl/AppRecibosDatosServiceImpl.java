package com.pizzati.clientes.services.impl;
import com.pizzati.clientes.entity.AppRecibosDatos;
import com.pizzati.clientes.repository.AppRecibosDatosRepository;
import com.pizzati.clientes.services.AppRecibosDatosService;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AppRecibosDatosServiceImpl implements AppRecibosDatosService {
    private final AppRecibosDatosRepository appRecibosDatosRepository;
    public AppRecibosDatosServiceImpl(AppRecibosDatosRepository appRecibosDatosRepository) {
        this.appRecibosDatosRepository = appRecibosDatosRepository;
    }
    @Override
    public int guardar(List<AppRecibosDatos> appRecibosDatos) {
       if(!appRecibosDatosRepository.saveAll(appRecibosDatos).isEmpty())return 1;else return 0;
    }
}