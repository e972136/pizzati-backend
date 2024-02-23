package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.VendedorGira;
import com.pizzati.clientes.entity.dao.VendedorGiraResponse;
import com.pizzati.clientes.repository.VendedorGiraRepository;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.services.VendedorGiraService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class VendedorGiraServiceImpl implements VendedorGiraService {
private final VendedorGiraRepository vendedorGiraRepository;
private final UsuarioService usuarioService ;

    public VendedorGiraServiceImpl(VendedorGiraRepository vendedorGiraRepository, UsuarioService usuarioService) {
        this.vendedorGiraRepository = vendedorGiraRepository;
        this.usuarioService = usuarioService;
    }

    @Override
    public List<VendedorGiraResponse> findAllByCiaAndIdvendedor(int cia, int idvendedor) {
        idvendedor=usuarioService.getIdVendedor(idvendedor).getVendedorid();
        List<VendedorGira> vendedorgira=vendedorGiraRepository.findAllByCiaAndIdvendedor(cia,idvendedor);
        return vendedorgira.stream().map(banco1 -> VendedorGiraResponse.of(banco1.getId(),banco1.getGira())).toList();
    }
}
