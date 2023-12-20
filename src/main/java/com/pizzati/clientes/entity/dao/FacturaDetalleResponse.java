package com.pizzati.clientes.entity.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.Producto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;

@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Builder
public class FacturaDetalleResponse implements Serializable {

    Long id;
    Long idFactura;
    int idProducto;
    String codigo;
    String productoDescripcion;
    int cantidad;
    String precioUnitario;
    String precioVendido;
    String costo;
    String total;
    int idUsuario;
    String observacion;
    int estado;

    public static FacturaDetalleResponse fromEntity(FacturaDetalle facturaDetalle){
        return FacturaDetalleResponse.of(
                facturaDetalle.getId(),
                facturaDetalle.getIdFactura(),
                facturaDetalle.getProducto().getId(),
                facturaDetalle.getProducto().getCodigo(),
                facturaDetalle.getProducto().getDescripcion(),
                facturaDetalle.getCantidad(),
                cambioFormatoAEstandar(facturaDetalle.getPrecioUnitario().toString()),
                cambioFormatoAEstandar(facturaDetalle.getPrecioVendido().toString()),
                cambioFormatoAEstandar(facturaDetalle.getProducto().getPreciocompra().toString()),
                cambioFormatoAEstandar(facturaDetalle.getTotal().toString()),
                facturaDetalle.getIdUsuario(),
                facturaDetalle.getObservacion(),
                facturaDetalle.getEstado()
        );
    }

}
