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
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codcategoria")
    int id;

    @Column(name = "categoria")
    String nombreCategoria;

    int cia;
    BigDecimal descuento;

    @Column(name = "comisión")
    BigDecimal comision;

    @Column(name = "observacionobligatoria")
    Boolean observacionObligatoria;

    int estado;
}
