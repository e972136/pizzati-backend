package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
public class SolicitudProductosRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int idusuario;
    int idgira;
    int cia;
}
