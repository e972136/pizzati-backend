package com.pizzati.clientes.entity.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(staticName = "of")
public class VendedorGiraResponse {
    @JsonProperty("id")
    int id;
    String gira;
}
