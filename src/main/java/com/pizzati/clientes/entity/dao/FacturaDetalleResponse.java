package com.pizzati.clientes.entity.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;

@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class FacturaDetalleResponse {

    Long id;
    Long idFactura;
    String productoDescripcion;
    int cantidad;
    String precioUnitario;
    String precioVendido;
    String total;
    int idUsuario;
    String observacion;
    int estado;

    public static FacturaDetalleResponse fromEntity(FacturaDetalle facturaDetalle){
        return FacturaDetalleResponse.of(
                facturaDetalle.getId(),
                facturaDetalle.getIdFactura(),
                facturaDetalle.getProducto().getDescripcion(),
                facturaDetalle.getCantidad(),
                cambioFormatoAEstandar(facturaDetalle.getPrecioUnitario().toString()),
                cambioFormatoAEstandar(facturaDetalle.getPrecioVendido().toString()),
                cambioFormatoAEstandar(facturaDetalle.getTotal().toString()),
                facturaDetalle.getIdUsuario(),
                facturaDetalle.getObservacion(),
                facturaDetalle.getEstado()
        );
    }
}
