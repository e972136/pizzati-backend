package com.pizzati.clientes.entity.dao;

import java.util.ArrayList;

public record DatosGuardado(Integer pedido, Integer usuario, Integer cia, ArrayList<String> errores) {
}
