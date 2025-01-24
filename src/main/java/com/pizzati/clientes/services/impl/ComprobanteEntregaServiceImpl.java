package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.vistas.VistaFacturasComprobante;
import com.pizzati.clientes.repository.ComprobanteEntregaDetalleRepository;
import com.pizzati.clientes.repository.ComprobanteEntregaRepository;
import com.pizzati.clientes.repository.FacturaRepository;
import com.pizzati.clientes.services.ComprobanteEntregaService;
import com.pizzati.clientes.services.VistaFacturasComprobanteService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ComprobanteEntregaServiceImpl implements ComprobanteEntregaService {
    private final ComprobanteEntregaRepository comprobanteEntregaRepository;
    private final ComprobanteEntregaDetalleRepository comprobanteEntregaDetalleRepository;
    private final FacturaRepository facturaRepository;
    private final VistaFacturasComprobanteService vistaFacturasComprobanteService;

    public ComprobanteEntregaServiceImpl(ComprobanteEntregaRepository comprobanteEntregaRepository, ComprobanteEntregaDetalleRepository comprobanteEntregaDetalleRepository, FacturaRepository facturaRepository, VistaFacturasComprobanteService vistaFacturasComprobanteService) {
        this.comprobanteEntregaRepository = comprobanteEntregaRepository;
        this.comprobanteEntregaDetalleRepository = comprobanteEntregaDetalleRepository;
        this.facturaRepository = facturaRepository;
        this.vistaFacturasComprobanteService = vistaFacturasComprobanteService;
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
    @Override
    public ComprobacionResponse comprobar(ComprobacionRequest comprobacionRequest) {
        ComprobacionResponse comprobacionResponse=new ComprobacionResponse();
        ComprobanteEntrega ce=findByFacturaid(comprobacionRequest.getId());
        if(ce==null)
        {
            comprobacionResponse.setId(0);
            comprobacionResponse.setRespuesta("No se posee comprobación realizada");
            return comprobacionResponse;
        }else if(ce.getEstado()==2){
            comprobacionResponse.setId(0);
            comprobacionResponse.setRespuesta("Este registro ya fue comprobado.");
            return comprobacionResponse;

        }else{
            List<VistaFacturasComprobante> vistaFacturasComprobantes =vistaFacturasComprobanteService.findAllByIdfacturaAndCia(ce.getFacturaid(),ce.getCia());
            for (VistaFacturasComprobante v: vistaFacturasComprobantes
            ) {
                if(v.getQtycomprobante().doubleValue()!=v.getQtyfactura().doubleValue()){
                    comprobacionResponse.setId(0);
                    comprobacionResponse.setRespuesta("Debe registrar todos los productos.");
                    return comprobacionResponse;
                }
                else{
                    ce.setEstado(2);
                    ce.setFechaprocesado(LocalDateTime.now());
                    Factura factura = facturaRepository.findByIdAndCia(ce.getFacturaid(),ce.getCia()).orElse(null);
                    factura.setComprobado(1);
                    comprobanteEntregaRepository.save(ce);
                    facturaRepository.save(factura);
                    comprobacionResponse.setId(ce.getId());
                    comprobacionResponse.setRespuesta("éxito.");
                    return comprobacionResponse;
                }
            }
        }
        return comprobacionResponse;
    }
}
