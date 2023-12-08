package com.pizzati.clientes.utilities;

public class GuardarPedidoObject {
    String cadena;
    int idpedido;
    int numeropedido;

    public GuardarPedidoObject() {
    }

    public GuardarPedidoObject(String cadena, int idpedido, int numeropedido) {
        this.cadena = cadena;
        this.idpedido = idpedido;
        this.numeropedido = numeropedido;
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }

    public int getIdpedido() {
        return idpedido;
    }

    public void setIdpedido(int idpedido) {
        this.idpedido = idpedido;
    }

    public int getNumeropedido() {
        return numeropedido;
    }

    public void setNumeropedido(int numeropedido) {
        this.numeropedido = numeropedido;
    }
}
