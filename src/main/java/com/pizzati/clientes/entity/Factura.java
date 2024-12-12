package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idfactura")
    Long id;

    @Column(name = "numerofactura")
    String numeroFactura;

    int tipo;
    int cia;

    @ManyToOne
    @JoinColumn(name="idcliente", nullable=false)
    @JsonProperty("clientes")
    Clientes cliente;

    @ManyToOne
    @JoinColumn(name="idvendedor", nullable=false)//usa nombre de columna
    @JsonProperty("vendedor")
    Vendedor idVendedor;

    BigDecimal subtotal;
    BigDecimal isv;
    BigDecimal total;

    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechafactura;

    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechaingreso;

    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechapago;

    BigDecimal saldo;

    int idusuario;

    String observacion;
    int condicionpago;
    String transporte;
    String guia;
    int estado;
    int comprobado;
    int op;
    int caiid;
}
