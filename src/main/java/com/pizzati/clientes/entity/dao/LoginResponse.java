package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class LoginResponse {
    int existe;
    int id_user;
    int comportamiento_caja;
}
