package com.pizzati.clientes.entity.dao;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.FacturaDetalle;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class FacturaResponse {
    Factura factura;
    List<FacturaDetalle> facturaDetalle;
}
