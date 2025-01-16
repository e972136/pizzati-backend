package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "chequeo_bodega")
@Data
public class ChequeoBodega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int idorden;
    String fechainiciochequeo;
    String fechafinalchequeo;
    int idusuario;
    int estado;
    int cia;
}

