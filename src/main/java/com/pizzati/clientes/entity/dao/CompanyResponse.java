package com.pizzati.clientes.entity.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(staticName = "of")
public class CompanyResponse {
    @JsonProperty("id_company")
    int idCompany;

    String company;
}
