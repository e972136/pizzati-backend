package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="caja_transacciones")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class CajaTransacciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int tipo;
    BigDecimal monto;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime fecha;
    String observacion;
    int iddocumento;
    int cia;
    int cajaid;


}
