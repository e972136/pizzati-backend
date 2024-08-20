package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ClientesWebDao {
    long id;
    String nombre;
    String rtn;
    String direccion;
    int gira;
    int departamento;
    Integer ciudad;
    BigDecimal limite;
    int cia;
}
