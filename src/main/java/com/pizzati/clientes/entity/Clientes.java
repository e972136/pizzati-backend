package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="clientes")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor

public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idcliente")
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
