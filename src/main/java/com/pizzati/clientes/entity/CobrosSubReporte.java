package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CobrosSubReporte implements Serializable {
    @Id
    int idpago;
    String metodopago;
    String referencia;
    String banco;
    int idrecibo;
    BigDecimal montopago;
    Date fechaefectiva;
}
