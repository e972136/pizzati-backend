package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@Table(name = "detalle_orden_de_pedido")
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class PedidoDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_orden_pedido")
    int id;
    @Column(name = "id_orden_de_pedido")
    int idpedido;
    int idproducto;
    @Column(name="codigo_producto")
    String codigoProducto;
    BigDecimal cantidad;
    BigDecimal preciounitario;
    BigDecimal preciovendido;
    @Column(name = "precio_elegido")
    Integer precioElegido;
    BigDecimal costo;
    BigDecimal total;
    @Column(name = "fecha_detalle")
    Date fechadetalle;
    int idusuario;
    String observacion;
    int estado;
    int cia;
    BigDecimal porcentajedescuento;
    @Column(name = "precioinicial")
    BigDecimal precioinicialp;
}
