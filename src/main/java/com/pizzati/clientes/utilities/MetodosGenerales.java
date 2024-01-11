package com.pizzati.clientes.utilities;

import com.pizzati.clientes.entity.dao.ProductoSolicitudTh;
import com.pizzati.clientes.entity.dao.ValoresFactura;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MetodosGenerales {
    public static String cambioFormatoAEstandar(String original){
        if(original.isEmpty()) {
            return original;
        }
        DecimalFormat formato = new DecimalFormat("#,###.##",new DecimalFormatSymbols(Locale.ENGLISH));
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

    public static ValoresFactura valoresFactura(BigDecimal total){
        BigDecimal subTotal = total.divide(BigDecimal.valueOf(1.15), RoundingMode.HALF_DOWN).setScale(2);
        BigDecimal isv = total.subtract(subTotal).setScale(2);
        return new ValoresFactura(subTotal,isv,total);
    }
}
