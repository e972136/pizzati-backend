package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "detalle_factura")
public class FacturaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddetalle")
    Long id;

    @Column(name = "idfactura")
    Long idFactura;

    @ManyToOne
    @JoinColumn(name="idproducto", nullable=false)
    @JsonProperty("producto")
    Producto producto;

    int cantidad;

    @Column(name = "preciounitario")
    BigDecimal precioUnitario;


    @Column(name = "preciovendido")
    BigDecimal precioVendido;

    BigDecimal costo;

    BigDecimal total;

    @Column(name = "fechadetalle")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date fechaDetalle;

    @Column(name = "idusuario")
    int idUsuario;

    String observacion;

    int estado;

    int cia;
}
