package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "chequeo_bodega_detalle")
public class ChequeoBodegaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int idchequeobodega;
    int idproducto;
    BigDecimal cantidad;
    int idusuario;
    String fecha;
    int estado;
    int cia;
}
