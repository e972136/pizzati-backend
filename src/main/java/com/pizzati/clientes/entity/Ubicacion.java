package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="ubicacion")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="codubicacion")
    Integer id;

    String ubicacion;
    String referencia;
    Integer estado;
    Integer cia;
}
