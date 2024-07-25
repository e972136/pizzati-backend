package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="unidad")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Unidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="codunidad")
    Integer id;
    String unidad;
    String referencia;
    Integer estado;
    Integer cia;
}
