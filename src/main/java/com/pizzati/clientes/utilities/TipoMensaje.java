package com.pizzati.clientes.utilities;

public enum TipoMensaje {
//    Referencia tipos de mensaje
//    https://getbootstrap.com/docs/4.0/components/alerts/
    WARNING("warning"),
    SUCCESS("success"),
    DANGER("danger"),
    INFO("info");
    private final String data;
    TipoMensaje(String data){
        this.data = data;
    }

    public String getData(){
        return data;
    }
}
