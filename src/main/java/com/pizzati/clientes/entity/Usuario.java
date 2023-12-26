package com.pizzati.clientes.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="usuario")
@Data
public class Usuario {
    @Id
    @Column(name="cod_user")
    int codUser;

    String user;

    String password;
    int cia;
    int vendedorid;
}

