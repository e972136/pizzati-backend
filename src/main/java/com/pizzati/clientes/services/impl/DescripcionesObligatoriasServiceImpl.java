package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.DescripcionesObligatorias;
import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.repository.DescripcionesObligatoriasRepository;
import com.pizzati.clientes.services.DescripcionesObligatoriasService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static java.util.Objects.isNull;

@Service
public class DescripcionesObligatoriasServiceImpl implements DescripcionesObligatoriasService {

    private final DescripcionesObligatoriasRepository descripcionesObligatoriasRepository;

    public DescripcionesObligatoriasServiceImpl(DescripcionesObligatoriasRepository descripcionesObligatoriasRepository) {
        this.descripcionesObligatoriasRepository = descripcionesObligatoriasRepository;
    }

    @Override
    public List<DescripcionesObligatorias> productosVendidos(Set<String> codigos) {
        return descripcionesObligatoriasRepository.findAllByCodigoProductoIn(codigos);
    }

    @Override
    public void saveObservacionesObligatorias(List<PedidoDetalle> list) {
        List<DescripcionesObligatorias> toSave = new ArrayList<>();
        for(PedidoDetalle p:list){
            if(isNull(p.getObservacion()) || p.getObservacion().isEmpty()){
                continue;
            }
            String[] split = p.getObservacion().split(",");
            for(String codigo:split){
                toSave.add(
                        DescripcionesObligatorias.of(
                        0,
                        p.getIdpedido(),
                        codigo,
                        p.getIdproducto(),
                        true
                ));
            }
        }
        if(!toSave.isEmpty()){
            descripcionesObligatoriasRepository.saveAll(toSave);
        }
    }
}
