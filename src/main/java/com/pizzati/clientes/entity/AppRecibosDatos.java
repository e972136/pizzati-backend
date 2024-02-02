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
public class AppRecibosDatos {
    @Id
    @Column(name="id")
    int id;
    int idrecibo;
    int tipo;
    String referencia;
    int idbanco;
    String observacion;
    int estado;
    int cia;
    Date fechadocumento;
    Date fechasistema;

}
