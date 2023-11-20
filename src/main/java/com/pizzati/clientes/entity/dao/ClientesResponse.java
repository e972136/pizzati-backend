package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor(staticName = "of")
public class ClientesResponse {
    Long id;
    String nombre;
    String rtn;
    String identidad;
    String direccion;
    int departamento;
    int ciudad;
    String numerotelefono;
    int gira;
    String extra;
    double limite;
    int diaslimite;
    int cia;
    int usuarioingreso;
    double saldo;
}
