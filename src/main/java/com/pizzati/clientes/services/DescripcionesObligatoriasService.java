package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.DescripcionesObligatorias;
import com.pizzati.clientes.entity.PedidoDetalle;

import java.util.List;
import java.util.Set;

public interface DescripcionesObligatoriasService {
    List<DescripcionesObligatorias> productosVendidos(Set<String> codigos);

    void saveObservacionesObligatorias(List<PedidoDetalle> list);
}
