package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponse {
    int idproducto;
    String codigo;
    String descripcion;
    int cia;
    int unidad;
    int existencia;
    int reserva;
    int inventariominimo;
    BigDecimal preciocompra;
    int idproveedor;
    BigDecimal factor;
    BigDecimal arancel;
    BigDecimal preciocompradolares;
    BigDecimal utilidad1;
    BigDecimal precio1;
    BigDecimal utilidad2;
    BigDecimal precio2;
    BigDecimal utilidad3;
    BigDecimal precio3;
    BigDecimal utilidad4;
    BigDecimal precio4;
    BigDecimal utilidad5;
    BigDecimal precio5;
    String costoenletras;
    String nombreMarca;
    String nombreCategoria;
    String nombreSubcategoria;
    String observacion;
    Date fechacreacion;
    Date ultimamodificacion;
    Date ultimacompra;
    int	idusuarioingresa;
    BigDecimal descuento;
    int ubicacion;
    int estado;
    BigDecimal precioinicial;
    String idregalar;
    String cantidadregalar;
    String requisito;
}
