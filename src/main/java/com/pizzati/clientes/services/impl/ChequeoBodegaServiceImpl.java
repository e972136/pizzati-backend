package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.ChequeoBodega;
import com.pizzati.clientes.entity.ChequeoBodegaDetalle;
import com.pizzati.clientes.repository.ChequeoBodegaDetalleRepository;
import com.pizzati.clientes.repository.ChequeoBodegaRepository;
import com.pizzati.clientes.services.ChequeoBodegaService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service

public class ChequeoBodegaServiceImpl implements ChequeoBodegaService {
    private final ChequeoBodegaRepository chequeoBodegaRepository;
    private final ChequeoBodegaDetalleRepository chequeoBodegaDetalleRepository;

    public ChequeoBodegaServiceImpl(ChequeoBodegaRepository chequeoBodegaRepository, ChequeoBodegaDetalleRepository chequeoBodegaDetalleRepository) {
        this.chequeoBodegaRepository = chequeoBodegaRepository;
        this.chequeoBodegaDetalleRepository = chequeoBodegaDetalleRepository;
    }
    @Override
    public ChequeoBodega findByIdorden(int id) {
        return chequeoBodegaRepository.findByIdorden(id).orElse(null);
    }
    @Override
    public Integer guardarChequeo(ChequeoBodega chequeoBodega) {
        ChequeoBodega b1=findByIdorden(chequeoBodega.getIdorden());
        if(b1==null){
            chequeoBodega.setFechainiciochequeo(""+LocalDateTime.now());
            chequeoBodega.setFechafinalchequeo(null);
            return chequeoBodegaRepository.save(chequeoBodega).getId();
        }else{
            return b1.getId();
        }
    }
    @Override
    public Integer guardarChequeoDetalle(ChequeoBodega chequeoBodega,List<ChequeoBodegaDetalle> chequeoBodegaDetalleList) {
        int valor=guardarChequeo(chequeoBodega);
        for (ChequeoBodegaDetalle c: chequeoBodegaDetalleList
        ) {
            c.setIdchequeobodega(valor);
            ChequeoBodegaDetalle examinar=chequeoBodegaDetalleRepository.findByIdproductoAndIdchequeobodega(c.getIdproducto(),valor).orElse(null);
            if(examinar==null){
                c.setFecha(""+LocalDateTime.now());
                chequeoBodegaDetalleRepository.save(c);
            }else{
                if(c.getIdusuario()==examinar.getIdusuario()){
                    if(examinar.getCantidad().doubleValue()<c.getCantidad().doubleValue()){
                        examinar.setCantidad(c.getCantidad());
                        examinar.setFecha(""+LocalDateTime.now());
                        chequeoBodegaDetalleRepository.save(examinar);
                    }
                }
            }
        }
        return valor;
    }
}