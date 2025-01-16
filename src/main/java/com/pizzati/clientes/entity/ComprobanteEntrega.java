package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="comprobante_entrega")
@AllArgsConstructor
@NoArgsConstructor
public class ComprobanteEntrega {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    int id;
    int facturaid;
    LocalDateTime fecha;
    int usuarioid;
    int cia;
    int estado;
    String numeroguia;
    int empresaenvio;
    LocalDateTime fechaprocesado;
}

