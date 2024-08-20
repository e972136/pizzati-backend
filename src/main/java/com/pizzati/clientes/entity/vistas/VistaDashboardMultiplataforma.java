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
@Table(name="dashboardmultiplataforma")
@NoArgsConstructor
@Immutable
@Data
public class VistaDashboardMultiplataforma {
    @Id
    int id;
    int cia;
    String filtro;
    String name;
    String legenda;
    String total;
}
