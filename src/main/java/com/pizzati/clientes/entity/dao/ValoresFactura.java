package com.pizzati.clientes.entity.dao;

import java.math.BigDecimal;

public record ValoresFactura(BigDecimal subTotal, BigDecimal isv, BigDecimal total) {
}
