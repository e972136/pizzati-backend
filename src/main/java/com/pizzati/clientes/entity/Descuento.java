package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="descuento")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Descuento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_descuento")
    Integer id;

	String descuento;
	int cia;
	String comodin1;
	String comodin2;
	int estado;
}
