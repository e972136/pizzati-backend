package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.ComprobanteEntrega;
import com.pizzati.clientes.entity.ComprobanteEntregaDetalle;
import com.pizzati.clientes.repository.ComprobanteEntregaDetalleRepository;
import com.pizzati.clientes.repository.ComprobanteEntregaRepository;
import com.pizzati.clientes.services.ComprobanteEntregaService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ComprobanteEntregaServiceImpl implements ComprobanteEntregaService {
    private final ComprobanteEntregaRepository comprobanteEntregaRepository;
    private final ComprobanteEntregaDetalleRepository comprobanteEntregaDetalleRepository;

    public ComprobanteEntregaServiceImpl(ComprobanteEntregaRepository comprobanteEntregaRepository, ComprobanteEntregaDetalleRepository comprobanteEntregaDetalleRepository) {
        this.comprobanteEntregaRepository = comprobanteEntregaRepository;
        this.comprobanteEntregaDetalleRepository = comprobanteEntregaDetalleRepository;
    }

    @Override
    public ComprobanteEntrega findByFacturaid(int id) {
        return comprobanteEntregaRepository.findByFacturaid(id).orElse(null);
    }

    @Override
    public Integer guardarComprobante(ComprobanteEntrega comprobanteEntrega) {
        ComprobanteEntrega b1=findByFacturaid(comprobanteEntrega.getFacturaid());
        if(b1==null){
            comprobanteEntrega.setFecha(LocalDateTime.now());
            comprobanteEntrega.setFechaprocesado(null);
            return comprobanteEntregaRepository.save(comprobanteEntrega).getId();
        }else{
            return b1.getId();
        }
    }

    @Override
    public Integer guardarComprobanteDetalle(ComprobanteEntrega comprobanteEntrega, List<ComprobanteEntregaDetalle> ComprobanteEntregaDetalleList) {
        int valor=guardarComprobante(comprobanteEntrega);
        for (ComprobanteEntregaDetalle c: ComprobanteEntregaDetalleList
        ) {
            c.setComprobanteid(valor);
            ComprobanteEntregaDetalle examinar=comprobanteEntregaDetalleRepository.findByProductoidAndComprobanteid(c.getProductoid(),valor).orElse(null);
            if(examinar==null){
                c.setFecha(""+LocalDateTime.now());
                comprobanteEntregaDetalleRepository.save(c);
            }else{
                if(c.getUsuarioid()==examinar.getUsuarioid()){
                    if(examinar.getCantidad()<c.getCantidad()){
                        examinar.setCantidad(c.getCantidad());
                        examinar.setFecha(""+LocalDateTime.now());
                        comprobanteEntregaDetalleRepository.save(examinar);
                    }
                }
            }
        }
        return valor;
    }
}
