package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reporte_Ventas implements Serializable {
    @Id
    @Column(name="id")
    int id;
    String nfactura;
    BigDecimal total;
    Date fecha;
    String cliente;
    String idgira;
    String nombregira;
    String idvendedor;



}
