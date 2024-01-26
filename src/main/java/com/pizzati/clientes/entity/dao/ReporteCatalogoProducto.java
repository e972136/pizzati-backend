package com.pizzati.clientes.entity.dao;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReporteCatalogoProducto{
        Integer idProducto;
        String codigo;
        String descripcion;
}
