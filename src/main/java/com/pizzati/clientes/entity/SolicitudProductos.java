package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitud_productos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @CreationTimestamp
    LocalDateTime fecha;
    int idusuario;
    int idgira;
    int estado;
    int cia;
}
