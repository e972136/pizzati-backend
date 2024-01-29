package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;


@Entity
@Table(name = "ajusteinventario")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AjusteInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    Integer id;

    @Column(name="n_documento")
    String nDocumento;

    Integer tipo;

    @Column(name="fecha")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date createdAt;

    @Column(name="totalcosto")
    BigDecimal totalCosto;

    int cia;

    @Column(name="usuarioid")
    int usuarioid;

    int estado;

    String observacion;
}
