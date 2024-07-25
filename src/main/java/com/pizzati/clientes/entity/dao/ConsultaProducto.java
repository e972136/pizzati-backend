package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaProducto {
    DatosProducto datosProducto;
    List<DatosItem> ubicaciones;
    List<DatosItem> unidades;
    String usuario;
    String sucursal;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DatosProducto{
        String codigo;
        String descripcion;
        String idcategoria;
        String categoriaStr;
        String marca;
        String marcaStr;
        String idsubcategoria;
        String subcategoriaStr;
        String idproveedor;
        String idproveedorStr;
        String preciocompra;
        String costoiniciallempiras;
        String factor;
        String preciocompradolares;
        String costoinicialdolar;
        String arancel;
        String ubicacion;
        String unidad;
        String []utilidades;
        String []precios;
        String observacion;
        String estado;
    }
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DatosItem {
        String id;
        String descripcion;
    }

}
