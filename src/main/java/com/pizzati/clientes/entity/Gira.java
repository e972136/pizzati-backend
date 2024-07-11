package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="gira")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Gira {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_gira")
    Integer id;
    String gira;
    int cia;
    String comodin;
    int id_vendedor;
    int estado;
}
