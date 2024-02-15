package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="apprecibosdatos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppRecibosDatos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    int id;
    int idrecibo;
    int tipo;
    String referencia;
    int idbanco;
    String observacion;
    int estado;
    int cia;
    BigDecimal monto;

    String fechadocumento;

    String fechasistema;
}
