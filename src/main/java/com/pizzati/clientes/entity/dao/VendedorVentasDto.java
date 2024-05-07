package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.math.BigDecimal;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class VendedorVentasDto {
    @Id
    int id;
    String nombre;
    int cia;
    int mes;
    int periodo;
    BigDecimal venta;
    BigDecimal saldo;
    long cantidad;

    String ventaStr;
    String saldoStr;

    public String getVentaStr() {
        return cambioFormatoAEstandar(venta.toString());
    }

    public String getSaldoStr() {
        return cambioFormatoAEstandar(saldo.toString());
    }
}
