package com.pizzati.clientes.utilities;

public class ClienteRetrofit {
    int idcliente;
    String cadena;

    public ClienteRetrofit(int idcliente, String cadena) {
        this.idcliente = idcliente;
        this.cadena = cadena;
    }

    public ClienteRetrofit() {
    }

    public int getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(int idcliente) {
        this.idcliente = idcliente;
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
}
