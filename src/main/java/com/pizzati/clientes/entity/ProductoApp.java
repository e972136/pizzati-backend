package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name = "producto")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoApp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idproducto")
    int id;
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
    int marca;
    int idcategoria;
    int idsubcategoria;
    int temporal;
    String observacion;
    String fechacreacion;
    String ultimamodificacion;
    String ultimacompra;
    int idusuarioingresa;
    String descuento;
    @Column(name="ubicación")
    int ubicacion;
    String precioinicial;
    String idregalar;
    String cantidadregalar;
    String requisito;
    String nameimg;
    String typeimg;
    String filepathimg;
    int estado;
}