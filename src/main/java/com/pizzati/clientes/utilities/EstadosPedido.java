package com.pizzati.clientes.utilities;

public enum EstadosPedido {
    ANULADO(0),
    INGRESADO(1),
    FACTURADO(2),
    CHEQUEADO(3);

    private final int val;

    EstadosPedido(int val) {
        this.val = val;
    }

    public int getVal(){
        return val;
    }
}
