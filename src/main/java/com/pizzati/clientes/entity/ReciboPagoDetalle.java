package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "detalle_recibopago")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReciboPagoDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="iddetalle")
    int id;

    @Column(name="idrecibo")
    int idRecibo;

    @Column(name="idfactura")
    int idFactura;

    BigDecimal abono;

    @Column(name="saldoanterior")
    BigDecimal saldoAnterior;

    @Column(name="nuevosaldo")
    BigDecimal nuevoSaldo;

    int cia;
    int estado;

    @Column(name="fechasistema")
    LocalDate fechaSistema;

    @Column(name="abono_interes")
    BigDecimal abonoInteres;

    @Column(name="gtotal")
    BigDecimal gTotal;
}
