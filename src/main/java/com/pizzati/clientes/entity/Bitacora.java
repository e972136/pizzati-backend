package com.pizzati.clientes.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
public class Bitacora {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name="tabla_afectada")
    String tablaAfectada;
    String descripcion;
    String antes;
    String despues;

    @Column(name="fecha_evento")
    LocalDateTime fechaEvento;

    @Column(name="usuario_id")
    int usuarioId;

}
