package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="bitacoravisitas")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class BitacoraVisitas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int idgira;
    LocalDateTime fechainicio;
    LocalDateTime fechafin;
    int estado;
    int cia;
}
