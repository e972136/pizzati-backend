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
    int codcategoria;

    @Column(name = "categoria")
    String nombreCategoria;

    int cia;
    BigDecimal descuento;

    @Column(name = "comisión")
    BigDecimal comision;

    int estado;
}
