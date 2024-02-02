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
@Table(name = "apprecibos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppRecibos {
    @Id
    @Column(name="id")
    int id;
    int idcliente;
    int nrecibo;
    Date fechaingreso;
    Date fechasistema;
    BigDecimal monto;
    int idvendedor;
    int cia;
    int tipo;
    int estado;
    String observacion;
}
