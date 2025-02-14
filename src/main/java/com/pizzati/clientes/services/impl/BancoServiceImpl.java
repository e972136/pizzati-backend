package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Banco;
import com.pizzati.clientes.entity.dao.BancoResponse;
import com.pizzati.clientes.repository.BancoRepository;
import com.pizzati.clientes.services.BancoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BancoServiceImpl implements BancoService {
    private final BancoRepository bancoRepository;

    public BancoServiceImpl(BancoRepository bancoRepository) {
        this.bancoRepository = bancoRepository;
    }
    @Override
    public List<BancoResponse> findAllByCia(int cia) {
        List<Banco> banco=bancoRepository.findAllByCia(cia);
        return banco.stream().map(banco1 -> BancoResponse.of(banco1.getId(),banco1.getNombre())).toList();
    }

    @Override
    public Banco findById(int bancoId) {
        return bancoRepository.findById(bancoId).get();
    }
}
