package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cobros {
    @Id
    @Column(name="reciboid")
    int id;
    String cliente;
    int idfactura;
    int codgira;
    String nombregira;
    Date fecharecibo;
    int idpago;
    String nrecibo;
    BigDecimal abono;
    BigDecimal saldoanterior;
    BigDecimal nuevosaldo;
    BigDecimal totalrecibo;
    String numerofactura;
    String tipo;
    String metodopago;
    String refeencia;
    String banco;
    BigDecimal montopago;
    Date fechaefectiva;
    int diferencia_de_dias;
    Date fechafactura;
}
