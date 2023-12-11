package com.pizzati.clientes.entity.dao;

import com.pizzati.clientes.entity.Factura;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;

@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Builder
public class FacturaListado {
    Long id;
    String numeroFactura;
    int tipo;
    int cia;
    String cliente;
    String vendedor;
    String total;
    String fechafactura;
    int idusuario;

    public static FacturaListado fromEntity(Factura factura){
        return FacturaListado.of(
                factura.getId(),
                factura.getNumeroFactura(),
                factura.getTipo(),
                factura.getCia(),
                factura.getCliente().getNombre(),
                factura.getIdVendedor().getNombreVendedor(),
                cambioFormatoAEstandar(factura.getTotal().toString()),
                factura.getFechafactura().toString().substring(0,10),
                factura.getIdusuario()
        );
    }
}
