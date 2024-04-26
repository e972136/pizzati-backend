package com.pizzati.clientes.entity.dao;

import com.pizzati.clientes.entity.Factura;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;


public record FacturaListado(
        Long id,
        String numeroFactura,
        int tipo,
        int condicionpago,
        int cia,
        int ordenPedido,
        String cliente,
        String vendedor,
        String total,
        String fechafactura,
        int idusuario
) {


    public static FacturaListado fromEntity(Factura factura){
        return new FacturaListado(
                factura.getId(),
                factura.getNumeroFactura(),
                factura.getTipo(),
                factura.getCondicionpago(),
                factura.getCia(),
                factura.getOp(),
                factura.getCliente().getNombre(),
                factura.getIdVendedor().getNombreVendedor(),
                cambioFormatoAEstandar(factura.getTotal().toString()),
                factura.getFechafactura().toString().substring(0,10),
                factura.getIdusuario()
        );
    }
}
