package com.pizzati.clientes.entity.dao.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@Table(name="estado_pedido_detalle")
@NoArgsConstructor
@Immutable
@Data
public class VistaEstadoPedidoDetalle {
    @Id
    int id;
    int idpedido;
    String codigoproducto;
    String descripcion;
    BigDecimal precio;
    BigDecimal cantidad;
    String observacion;
    int cia;
}
