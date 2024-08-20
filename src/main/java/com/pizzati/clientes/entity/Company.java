package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="company")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_company")
    int id;
    String company;
    String rtn;
    String direccion;
    byte[] img;
    int limitefac;
    int limiteci;
    String abreviatura;

}
