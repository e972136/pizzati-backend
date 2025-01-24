package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="clientes")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Builder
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
    BigDecimal limite;
    int diaslimite;
    int cia;
    int usuarioingreso;
    BigDecimal saldo;
    String propietario;
    String encargado;
    String observacion;
    String nicho;
    String nameimg;
    String typeimg;
    String filepathimg;

    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechacreacion;

    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechaultimacompra;

    String descuento;
    int estado;

    @Column(nullable = true)
    Integer usuariomodifica;
}
