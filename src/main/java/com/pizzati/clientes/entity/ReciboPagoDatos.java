package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "recibopago_datos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReciboPagoDatos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_dato")
    int id;

    @Column(name="idrecibo")
    int idRecibo;
    int tipo;
    String referencia;

    @Column(name="id_banco")
    int idBanco;

    @Column(name="id_cuenta")
    int idCuenta;
    String observacion;
    int estado;
    int cia;
    BigDecimal monto;
    LocalDate fecha;

    @Column(name="fecha_sistema")
    LocalDateTime fechaSistema;
}
