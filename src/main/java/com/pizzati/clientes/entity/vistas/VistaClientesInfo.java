package com.pizzati.clientes.entity.vistas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="v_clientes_info")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VistaClientesInfo {
    @Id
    @Column(name="idcliente")
    Long id;
    String nombre;
    String rtn;
    String ciudad_id;
    String departamento_id;
    String ciudad_departamento;
    String ciudad_nombre;
    String departamento_nombre;
    String gira_id;
    @Column(name="gira_nombre")
    String gira;
    String vendedor;
    int cia;
}
