package com.pizzati.clientes.entity.vistas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;


@Entity
@Table(name="pedidoschequeo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VistaPedidosChequeo {
    @Id
    int id;
    int idorden;
    String norden;
    int cia;
    String ncliente;
    int idproducto;
    String codigo;
    String descripcion;
    BigDecimal qtypedido;
    Integer idchequeo;
    BigDecimal qtychequeado;
    Integer idusuario;
}