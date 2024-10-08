package com.pizzati.clientes.utilities;

public enum CondicionPago {
    CREDITO(0),
    CONTADO(1);
    private final int val;
    CondicionPago(int val) {
        this.val = val;
    }
    public String getVal(){
        return val+"";
    }
}
