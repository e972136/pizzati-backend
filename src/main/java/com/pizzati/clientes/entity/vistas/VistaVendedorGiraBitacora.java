package com.pizzati.clientes.entity.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@Table(name="vendedor_bitacora_gira")
@NoArgsConstructor
@Immutable
@Data
public class VistaVendedorGiraBitacora {
    @Id
    @Column(name="idgira")
    int idgira;
    @Column(name = "id")
    int idvendedor;
    String gira;
    BigDecimal cantidadclientes;
    int cia;
    LocalDateTime fechainiciobitacora;
}
