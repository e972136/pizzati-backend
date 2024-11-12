package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "solicitud_productos_detalle")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudProductosDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String codigo;
    String descripcion;
    String observacion;
    int idproducto;
    int idsolicitud;
}
