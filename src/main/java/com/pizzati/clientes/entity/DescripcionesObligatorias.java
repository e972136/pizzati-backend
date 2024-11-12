package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="descripciones_obligatorias")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Builder
public class DescripcionesObligatorias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_descripciones_obligatorias")
    int id;

    @Column(name = "idpedido")
    int idPedido;

    @Column(name = "codigoproducto")
    String codigoProducto;

    @Column(name = "idproducto")
    int idProducto;
    boolean estado;
}
