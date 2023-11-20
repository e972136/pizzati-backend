package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioRequest {
    String user;
    String password;
}

