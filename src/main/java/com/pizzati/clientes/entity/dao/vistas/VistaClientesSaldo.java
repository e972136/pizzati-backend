package com.pizzati.clientes.entity.dao.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@Table(name="v_clientes_saldo")
@NoArgsConstructor
@Immutable
@Data
public class VistaClientesSaldo {
    @Id
    @Column(name ="idcliente")
    long id;

    String nombre;
    String direccion;
    BigDecimal limite;

    @Column(name = "saldo_actual")
    BigDecimal saldoActual;

    @Column(name = "cantidad_facturas")
    int cantidadFacturas;

    @Column(name = "cantidad_facturas_deben")
    int cantidadFacturasDeben;

    int cia;
}
