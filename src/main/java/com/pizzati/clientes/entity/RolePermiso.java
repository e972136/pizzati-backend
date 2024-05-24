package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "role_permiso")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolePermiso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int roleid;
    int permisoid;
    int estado;

}
