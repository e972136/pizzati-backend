package com.pizzati.clientes.entity.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.Clientes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ClientesResponse {
    Long id;
    String nombre;
    String rtn;
    String identidad;
    String direccion;
    int departamento;
    int ciudad;
    String numerotelefono;
    int gira;
    String extra;
    BigDecimal limite;
    int diaslimite;
    int cia;
    int usuarioingreso;
    BigDecimal saldo;

    int estado;

    public static ClientesResponse fromEntity(Clientes clientes){
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        ClientesResponse clientesResponse;
        try {
            clientesResponse = mapper.readValue(mapper.writeValueAsString(clientes), ClientesResponse.class);
        } catch (JsonProcessingException e) {
            System.out.println("patito: "+e.getMessage());
            clientesResponse = null;
//            throw new RuntimeException(e);
        }
        return clientesResponse;
    }
}
