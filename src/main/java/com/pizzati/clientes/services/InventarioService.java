package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioDAO;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioRequest;

import java.util.List;

public interface InventarioService {
    List<AjusteEntradaInventarioDAO> findAllajusteEntradaInventario(Integer tipoAjuste);

    AjusteEntradaInventarioDAO setAjusteEntradaInventario(AjusteEntradaInventarioRequest ajusteEntradaInventarioRequest );
}
