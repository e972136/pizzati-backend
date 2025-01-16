package com.pizzati.clientes.entity;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name="detalle_comprobante_entrega")
public class ComprobanteEntregaDetalle {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    int id;
    int comprobanteid;
    int productoid;
    int cantidad;
    String fecha;
    int usuarioid;
    int estado;
    int cia;
}

