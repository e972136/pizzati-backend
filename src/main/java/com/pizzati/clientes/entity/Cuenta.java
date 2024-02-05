package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cuenta")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cuenta")
    Integer id;

    @Column(name="id_banco")
    Integer bancoId;

    @Column(name="n_cuenta")
    String cuenta;

    Integer cia;

    BigDecimal monto;

    Integer estado;
}
