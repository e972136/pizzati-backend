package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name="bitacoravisitasdetalle")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class BitacoraVisitasDetalle {
    @Id
    int id;
    int idbitacora;
    int idcliente;
    String descripcionvisita;
    LocalDateTime fechavisita;
}
