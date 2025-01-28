package com.pizzati.clientes.utilities;

import java.util.Map;

import static java.util.Map.entry;

public class TipoDocumento {

    public static final Map<Integer,String> TIPO_DOCUMENTO = Map.ofEntries(
            entry(1, "ORDEN-COMPRA"),
            entry(2, "FACTURA"),
            entry(3, "ANULACION-FACTURA"),
            entry(4, "NOTA-CREDITO"),
            entry(5, "ANULA-NOTA-CREDITO"),
            entry(6, "AJUSTE-SALIDA"),
            entry(7, "AJUSTE-ENTRADA")
    );


}
