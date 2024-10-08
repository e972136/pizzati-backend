package com.pizzati.clientes.utilities;

public enum TipoCompra {
    CP(0),
    ORIGINAL(1);
    private final int val;
    TipoCompra(int val) {
        this.val = val;
    }
    public int getVal(){
        return val;
    }
}
