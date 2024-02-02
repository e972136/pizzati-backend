package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="apprecibosdetalle")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppRecibosDetalle {
    @Id
    @Column
    int id;
    int idapprecibo;
    int idfactura;
    BigDecimal monto;
    BigDecimal saldoanterior;
    BigDecimal nuevosaldo;
    int cia;
    int estado;
    Date fechasistema;

}
