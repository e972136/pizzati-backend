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
@NoArgsConstructor
@AllArgsConstructor
@Table(name="vista_clientes_disponible")
public class VistaClientesDisponible {
    @Id
    int id;
    String nombre;
    String rtn;
    String identidad;
    String direccion;
    int departamento;
    int ciudad;
    String numerotelefono;
    int gira;
    int extra;
    int diaslimite;
    int usuarioingreso;
    BigDecimal saldo;
    BigDecimal limite;
    BigDecimal spedido;
    BigDecimal sfactura;
    BigDecimal disponible;
    int cia;
}
