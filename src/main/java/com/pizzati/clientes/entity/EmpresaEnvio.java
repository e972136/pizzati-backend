package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "c_despacho")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class EmpresaEnvio {
    @Id
    int id;
    String nombre;
    int estado;
    int cia;

}
