package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="proveedor")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor

public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idproveedor")
    Integer id;

    String proveedor;
    Integer cia;
    String rtn;
    Integer pais;
    BigDecimal saldo;
    String telefono;
    Integer estado;
}
