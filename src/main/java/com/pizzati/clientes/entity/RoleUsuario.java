package com.pizzati.clientes.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "role_usuario")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    int roleid;
    int usuarioid;
    int cia;
    int estado;

}
