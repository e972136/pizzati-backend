package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="ciudad")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Builder
public class Ciudad {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_ciudad")
    int id;

    @Column(name="id_departamento")
    int idDepartamento;

    String ciudad;
    String comodin;
    int estado;
}
