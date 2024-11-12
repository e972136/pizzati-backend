package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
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

    @Transient
    int existenciaDisponible;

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
    String precioinicial;
    String idregalar;
    String cantidadregalar;
    String requisito;
    String nameimg;
    String typeimg;
    String filepathimg;

    @ManyToOne
    @JoinColumn(name="marca", nullable=false)
    @JsonProperty("marca")
    Marca marca;

    @ManyToOne
    @JoinColumn(name="idcategoria")
    Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "idsubcategoria")
    Subcategoria subcategoria;

    String observacion;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date fechacreacion;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date ultimamodificacion;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date ultimacompra;

    int	idusuarioingresa;
    BigDecimal descuento;

    @Column(name = "ubicación")
    int ubicacion;

    int estado;

    public Producto(int id) {
        this.id = id;
    }

    public int getExistenciaDisponible(){
        return existencia-reserva;
    }
}
