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
@Table(name = "v_productos")
@NoArgsConstructor
@Immutable
@Data
public class VistaProductos {
    @Id
    @Column(name = "idproducto")
    int id;
    String codigo;
    String descripcion;
    int cia;
    int existencia;
    int reserva;
    int existencianeta;
    BigDecimal precio1;
    BigDecimal precio2;
    BigDecimal precio3;
    BigDecimal preciocompra;
    @Column(name = "costo_letras")
    String costoLetras;
}
