package com.pizzati.clientes.utilities;

import com.pizzati.clientes.entity.SolicitudProductos;
import com.pizzati.clientes.entity.SolicitudProductosDetalle;
import com.pizzati.clientes.entity.dao.SolicitudProductosRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GuardarSolicitudObject {
    SolicitudProductosRequest solicitudProductosRequest;
    List<SolicitudProductosDetalle> solicitudProductosDetalleList;
}

