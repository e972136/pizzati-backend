package com.pizzati.clientes.entity.dao.vistas;

import groovy.transform.Immutable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@AllArgsConstructor
@Table(name="estado_pedido")
@NoArgsConstructor
@Immutable
@Data
public class VistaEstadoPedido {
    @Id
    int id;
    int norden;
    int condicionpago;
    String cliente;
    BigDecimal total;
    String estado;
    int conteo;
    int usuario;
    int cia;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime fecha;

}
