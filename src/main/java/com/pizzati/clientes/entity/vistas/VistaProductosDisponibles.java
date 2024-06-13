package com.pizzati.clientes.entity.vistas;

import groovy.transform.Immutable;
import jdk.jfr.Enabled;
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
@Table(name="productos_disponibles")
@NoArgsConstructor
@Immutable
@Data
public class VistaProductosDisponibles {
    @Id
    @Column(name = "idproducto")
    int id;
    String codigo;
    String descripcion;
    int cia;
    @Column(name="existencia_total")
    int existenciatotal;
    BigDecimal precio1;
    BigDecimal precio2;
    BigDecimal precio3;
    BigDecimal preciocompra;
    @Column(name = "costo_letras")
    String costoLetras;
    BigDecimal descuento;
    String idregalar;
}
