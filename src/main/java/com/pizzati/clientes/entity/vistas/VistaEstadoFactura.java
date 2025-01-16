package com.pizzati.clientes.entity.vistas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Entity
@Data
@Table(name="estado_factura")
@AllArgsConstructor
@NoArgsConstructor
public class VistaEstadoFactura {
    @Id
    int idfactura;
    String numerofactura;
    String condicionpago;
    String nombre;
    BigDecimal total;
    int estado;
    int conteo;
    int idusuario;
    int cia;
    String fecha;
}
