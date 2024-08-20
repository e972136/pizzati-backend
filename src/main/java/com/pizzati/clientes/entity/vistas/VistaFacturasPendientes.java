package com.pizzati.clientes.entity.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@AllArgsConstructor
@Table(name="facturaspendientes")
@NoArgsConstructor
@Immutable
@Data
public class VistaFacturasPendientes {
    @Id
    int idfactura;
    String numerofactura;
    BigDecimal total;
    BigDecimal saldo;
    BigDecimal mpendiente;
    int idcliente;
    int tipo;
    String fechafactura;
    int cia;
}
