package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.DispositivosRegistrados;
import com.pizzati.clientes.repository.DispositivosRegistradosRepository;
import com.pizzati.clientes.services.DispositivosRegistradosService;
import org.springframework.stereotype.Service;

@Service
public class DispositivosRegistradosServiceImpl implements DispositivosRegistradosService {

private final DispositivosRegistradosRepository dispositivosRegistradosRepository;

    public DispositivosRegistradosServiceImpl(DispositivosRegistradosRepository dispositivosRegistradosRepository) {
        this.dispositivosRegistradosRepository = dispositivosRegistradosRepository;
    }


    @Override
    public int verificar(String dispositivo) {
        DispositivosRegistrados d=dispositivosRegistradosRepository.findByDispositivo(dispositivo);
        if(d!=null)
        return d.getEstado();
        else
        return 0;
    }
}
