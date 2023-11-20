package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vendedor")
    int id;

    @Column(name = "vendedor")
    String nombreVendedor;

    @Column(name = "tipo_comision")
    String tipoComision;


    @Column(name = "fecha_ingreso")
    @JsonFormat(pattern="yyyy-MM-dd")
    Date fechaIngreso;

    BigDecimal sueldo;
    BigDecimal deducciones;

    @Column(name = "sueldo_neto")
    BigDecimal sueldoNeto;

    int estado;
    String direccion;
    String telefono;
    int cia;
}