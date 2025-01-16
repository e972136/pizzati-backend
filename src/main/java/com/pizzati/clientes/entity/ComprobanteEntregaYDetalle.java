package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ComprobanteEntregaYDetalle {
    ComprobanteEntrega comprobanteEntrega;
    List<ComprobanteEntregaDetalle> comprobanteEntregaDetalle;
}

