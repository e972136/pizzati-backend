package com.pizzati.clientes.entity.vistas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

import javax.persistence.*;

@Entity
@Table(name = "v_reporte_venta")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Immutable
public class VistaReporteVenta {
    @Id
    @Column(name = "idproducto")
    int idProducto;

    String codigo;
    String descripcion;
    int cia;

    @Column(name = "unidades_vendidas")
    Integer unidadesVendidas;


}
