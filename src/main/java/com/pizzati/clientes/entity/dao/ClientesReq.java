package com.pizzati.clientes.entity.dao;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Data
public class ClientesReq {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idcliente")
    int id;
    String nombre;
    String rtn;
    String identidad;
    String telefono;
    String propietario;
    String encargado;
    String direccion;
    String observacion;
    String cia;
    String usuarioingreso;
}
