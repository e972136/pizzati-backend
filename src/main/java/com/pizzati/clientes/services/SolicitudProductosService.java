package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.SolicitudProductos;
import com.pizzati.clientes.entity.SolicitudProductosDetalle;
import com.pizzati.clientes.utilities.GuardarSolicitudObject;

import java.util.List;


public interface SolicitudProductosService {
    public Integer saveSolicitud(SolicitudProductos solicitudProductos, List<SolicitudProductosDetalle> solicitudProductosDetalles);
}
