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
@Table(name = "detalle_pedido_chequeo_bodega")
public class PedidoChequeoDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_detalle_pedido_bodega")
    Long id;

    @Column(name = "id_pedido_bodega")
    int idPedidoBodega;

    @ManyToOne
    @JoinColumn(name="id_producto", nullable=false)
    @JsonProperty("producto")
    Producto producto;

    int cantidad;


    @Column(name = "fecha")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    LocalDateTime fecha;



    @Column(name = "idusuario")
    int idUsuario;
    int cia;
    int estado;
}
