package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.sql.Blob;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CatalogoClientes implements Serializable {
    @Id
    @Column(name="ID")
    int id;
    String rtn;
    String nombre;
    String direccion;
    String telefono;
    String company;
    //byte[] img;
    String depto;



}
