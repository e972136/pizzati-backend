package com.pizzati.clientes.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "kardex")
public class Kardex {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento")
    Long id;

    @Column(name = "fecha ")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    LocalDateTime fecha;

    @Column(name = " id_documento ")
    int  idDocumento ;

    @Column(name = "tipo_documento ")
    int tipoDocumento ;

    @Column(name = "saldo_actual ")
    BigDecimal saldoActual;

    @Column(name = "cantidad ")
    BigDecimal cantidad ;

    @Column(name = "saldo_final ")
    BigDecimal saldoFinal;

    @ManyToOne
    @JoinColumn(name="id_producto", nullable=false)
    @JsonProperty("producto")
    Producto producto;

    @Column(name = "cia")
    int cia;

    @Column(name = "idusuario")
    int idUsuario ;

    @Column(name = "estado ")
    String estado;


}
