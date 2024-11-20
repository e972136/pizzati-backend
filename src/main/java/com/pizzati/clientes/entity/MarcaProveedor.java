package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarcaProveedor {
    List<Marca> marca;
    List<Proveedor> proveedor;
    List<Unidad> unidad;
    List<Ubicacion> ubicacion;
}
