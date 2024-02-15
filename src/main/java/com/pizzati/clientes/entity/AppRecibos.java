package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "apprecibos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppRecibos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    Integer id;
    int idcliente;
    int nrecibo;
    String fechaingreso;
    String fechasistema;
    BigDecimal monto;
    int idvendedor;
    int cia;
    int tipo;
    int estado;
    String observacion;
}
