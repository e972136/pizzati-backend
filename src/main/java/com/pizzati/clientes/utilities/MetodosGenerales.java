package com.pizzati.clientes.utilities;

import java.text.DecimalFormat;

public class MetodosGenerales {
    public static String cambioFormatoAEstandar(String original){
        if(original.isEmpty()) {
            return original;
        }
        DecimalFormat formato = new DecimalFormat("#,###.##");
        String v=original;
        try {
            v = formato.format(Double.parseDouble(original));
        }catch(Exception e){
            return v;
        }
        if(!v.contains(".")){
            v = v+".00";
        }
        else
        {
            int pos=v.length()-v.indexOf(".");
            if(pos<=2){
                v = v + "0";
            }
        }
        return v;
    }
}
