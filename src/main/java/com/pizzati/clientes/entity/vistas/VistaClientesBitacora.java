package com.pizzati.clientes.entity.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@AllArgsConstructor
@Table(name="clientes_bitacora")
@NoArgsConstructor
@Immutable
@Data
public class VistaClientesBitacora {
    @Id
    int idcliente;
    String nombre;
    String direccion;
    String rtn;
    int idgira;
    String gira;
    String visitado;
    int cia;
}
