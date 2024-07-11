package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaCliente {
    DatosCliente datosCliente;

    List<DatosItem> extra;

    List<DatosItem> descuento;

    List<DatosItem> giras;

    List<DatosItem> nichos;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DatosCliente {
        String identidad;
        String rtn;
        String nombre;
        String telefono;
        String propietario;
        String encargado;
        String direccion;
        String codcat;
        String departamento;
        String codcat1;
        String ciudad;
        String limite;
        String diaslimite;
        String estado;
        String observacion;
        String extra;
        String descuento;
        String gira;
        String nicho;
        byte[] nameimg;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DatosItem {
        String id;
        String descripcion;
    }
}
