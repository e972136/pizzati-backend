package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "recibopago")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReciboPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_recibo")
    int id;

    @Column(name="numero_recibo")
    String numeroRecibo;
    int tipo;
    LocalDate fecha;
    String descripcion;

    @Column(name="idcliente")
    int idCliente;

    @Column(name="idvendedor")
    int idVendedor;
    int cia;
    BigDecimal total;

    @Column(name="fechaingreso")
    LocalDate fechaIngreso;
    int estado;

    @Column(name="abono_interes")
    BigDecimal abonoInteres;

    @Column(name="gTotal")
    BigDecimal gtotal;

}
