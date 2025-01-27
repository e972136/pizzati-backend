package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.VendedorGira;
import com.pizzati.clientes.entity.dao.VendedorGiraResponse;
import com.pizzati.clientes.repository.VendedorGiraRepository;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.services.VendedorGiraService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@Slf4j
public class VendedorGiraServiceImpl implements VendedorGiraService {
private final VendedorGiraRepository vendedorGiraRepository;
private final UsuarioService usuarioService ;

    public VendedorGiraServiceImpl(VendedorGiraRepository vendedorGiraRepository, UsuarioService usuarioService) {
        this.vendedorGiraRepository = vendedorGiraRepository;
        this.usuarioService = usuarioService;
    }

    @Override
    public List<VendedorGiraResponse> findAllByCiaAndIdvendedor(int cia, int idvendedor) {
        try{
            idvendedor=usuarioService.getIdVendedor(idvendedor).getVendedorid();
        }catch (Exception e){
            log.info("cia "+cia+" idvendedor "+idvendedor);
            log.info(e.getMessage());
            return new ArrayList<>();
        }


        List<VendedorGira> vendedorgira=vendedorGiraRepository.findAllByCiaAndIdvendedor(cia,idvendedor);
        return vendedorgira.stream().map(banco1 -> VendedorGiraResponse.of(banco1.getId(),banco1.getGira())).toList();
    }
}
