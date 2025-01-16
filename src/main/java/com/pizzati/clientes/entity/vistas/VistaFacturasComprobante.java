package com.pizzati.clientes.entity.vistas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "facturascomprobante")
public class VistaFacturasComprobante {
    @Id
    int id;
    int idfactura;
    String nfactura;
    int cia;
    String ncliente;
    int idproducto;
    String codigo;
    String descripcion;
    BigDecimal qtyfactura;
    Integer idcomprobante;
    BigDecimal qtycomprobante;
    Integer usuarioid;
    String nguia;
    Integer empresaenvio;
}