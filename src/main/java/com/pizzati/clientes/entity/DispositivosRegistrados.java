package com.pizzati.clientes.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="app_dispositivospermitidos")
@Data
public class DispositivosRegistrados {
    @Id
    @Column(name="id")
    int id;
    String dispositivo;
    int estado;


}
