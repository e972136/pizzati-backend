package com.pizzati.clientes.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "orden_de_pedido")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idorden")
    int id;
    @Column(name = "numero_orden")
    int numeroorden;
    int tipo;
    int cia;
    int idcliente;
    int idvendedor;
    BigDecimal subtotal;
    BigDecimal isv;
    BigDecimal total;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date fechaorden;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime fechaingreso;
    int idusuario;
    String observacion;
    int condicionpago;
    int estado;
    int cotid;
    String nombrereferencia;
    byte[] firma;
    String dispositivo;
    String localizacion;

}
