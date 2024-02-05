package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "cheque")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cheque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cheque")
    int id;

    @Column(name="numerocheque")
    String numeroCheque;

    @Column(name="paguese_a")
    String pagueseA;

    String descripcion;

    @Column(name="tipo")
    int tipoId;

    BigDecimal monto;

    @Column(name="cuenta")
    int cuentaId;

    Date fecha;

    int estado;

    int cia;

    @Column(name="fecha_sistema")
    LocalDateTime fechaSistema;


    @Column(name="anulado_razon")
    String anuladoRazon;


    @Column(name="anulado_fecha")
    Date anuladoFecha;


    @Column(name="anulado_por_usuario")
    Integer anuladoPor;
}
