package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pedidochequeo")
public class PedidoChequeo {
    @Id
    @Column(name = "id_pedido_chequeo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "numero_pedido")
    String numeroPedido;

    @ManyToOne
    @JoinColumn(name="id_cliente", nullable=false)
    @JsonProperty("cliente")
    Clientes clientes;

    @Column(name = "fecha_sistema")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    LocalDateTime fechaSistema;

    @Column(name = "fecha_pedido")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    LocalDateTime fechaPedido;

    int cia;
    int estado;
    int id_usuario;
    String observacion;


}
