package com.pizzati.clientes.entity.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
@Entity
@AllArgsConstructor
@Table(name="ventasxvendedorxmesxgira")
@NoArgsConstructor
@Immutable
@Data
public class VistaVentasxvendedorxmesxgira {
    @Id
    @Column(name="idusuario")
    int id;
    String usuario;
    int idvendedor;
    String vendedor;
    BigDecimal totalmensual;
    String mensaje;
    int cia;

}
