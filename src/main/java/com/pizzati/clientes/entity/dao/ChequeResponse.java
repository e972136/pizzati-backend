package com.pizzati.clientes.entity.dao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

public record ChequeResponse(
        int id,
        String numeroCheque,
        String pagueseA,
        String descripcion,
        int tipo,
        BigDecimal monto,
        String cuenta,
        String fecha,
        int estado,
        int cia,
        String fechaSistema,
        String anuladoRazon,
        String anuladoFecha,
        Integer anuladoPor
) {

}
