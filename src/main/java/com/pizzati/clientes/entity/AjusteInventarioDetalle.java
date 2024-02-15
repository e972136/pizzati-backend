package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "detalle_ajusteinventario")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AjusteInventarioDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    Integer id;

    @Column(name="ajusteid")
    int ajusteid;

    @Column(name="idproducto")
    int idProducto;

    int cantidad;

    @Column(name="fecha")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date createdAt;

    BigDecimal costo;

    BigDecimal p1;

    int cia;

    int estado;

    String obs;
}
