package com.pizzati.clientes.entity.dao;

public record KardexWeb(
        String fecha,
        String idDocumento,
        String tipoDocumento,
        String saldoActual,
        String cantidad,
        String saldoFinal,
        String idUsuario
) {
}
