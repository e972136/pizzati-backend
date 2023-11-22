package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Subcategoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
            @Column(name = "codsubcategoria")
    int id;

    @Column(name = "idcategoria")
    int idCategoria;

    @Column(name = "subcategoria")
    String nombreSubCategoria;

    BigDecimal comision;
    BigDecimal descuento;
    int estado;
    int cia;
}
