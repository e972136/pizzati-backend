package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="apprecibosdetalle")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppRecibosDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    int id;
    int idapprecibo;
    int idfactura;
    BigDecimal monto;
    BigDecimal saldoanterior;
    BigDecimal nuevosaldo;
    int cia;
    int estado;
    String fechasistema;

}
