package com.pizzati.clientes.entity.vistas;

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
@Table(name="v_recibo")
@NoArgsConstructor
@Immutable
@Data
public class VistaRecibos {
    @Id
    @Column(name = "id_recibo")
    int id;
    @Column(name = "numero_recibo")
    String numerorecibo;
    String fecha;
    int idfactura;
    String numerofactura;
    BigDecimal abono;
    BigDecimal saldoanterior;
    BigDecimal nuevosaldo;
    String nombre;
    String tipo;
    int cia;
}
