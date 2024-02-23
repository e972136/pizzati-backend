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
public class FacturasPorVencer implements Serializable {
    @Id
    @Column(name="id")
    int id;
    String nfactura;
    Date fecha_factura;
    BigDecimal total;
    BigDecimal saldo;
    String cliente;
    int diascredito;
    int dias_restantes;
    String vendedor;
    Date fecha_vencimiento;




}
