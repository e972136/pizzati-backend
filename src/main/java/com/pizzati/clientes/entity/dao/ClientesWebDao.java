package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ClientesWebDao {
    long id;
    String identidad;
    String rtn;
    String nombre;
    String propietario;
    String encargado;
    String numerotelefono;
    String direccion;
    String observacion;
    int gira;
    int departamento;
    Integer ciudad;
    BigDecimal limite;
    String descuento;
    String extra;
    int diaslimite;
    int cia;
}
