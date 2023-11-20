package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(staticName = "of")
public class LoginResponse {
    int existe;
    int id_user;

}
