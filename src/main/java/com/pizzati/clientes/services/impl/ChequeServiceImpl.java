package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Cheque;
import com.pizzati.clientes.entity.Cuenta;
import com.pizzati.clientes.entity.dao.ChequeResponse;
import com.pizzati.clientes.repository.ChequeRepository;
import com.pizzati.clientes.repository.CuentaRepositery;
import com.pizzati.clientes.services.ChequeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

@Service
public class ChequeServiceImpl implements ChequeService {

    private final ChequeRepository chequeRepository;
    private final CuentaRepositery cuentaRepositery;

    public ChequeServiceImpl(ChequeRepository chequeRepository, CuentaRepositery cuentaRepositery) {
        this.chequeRepository = chequeRepository;
        this.cuentaRepositery = cuentaRepositery;
    }

    @Override
    public List<ChequeResponse> findCheques(int cia, int cuenta) {
        Map<Integer, String> cuentas = cuentaRepositery.findAll().stream().collect(Collectors.toMap(Cuenta::getId, Cuenta::getCuenta));

        List<Cheque> bd = new ArrayList<>();
        if(cuenta!=0){
            bd =  chequeRepository.findAllByCiaAndCuentaId(cia,cuenta);
        }
        else{
            bd = chequeRepository.findAllByCia(cia);
        }


        return bd.stream().map(c -> new ChequeResponse(
                        c.getId(),
                        c.getNumeroCheque(),
                        c.getPagueseA(),
                        c.getDescripcion(),
                        c.getTipoId(),
                        c.getMonto(),
                        getCuenta(c.getCuentaId(),cuentas),
                        c.getFecha() + "",
                        c.getEstado(),
                        c.getCia(),
                        c.getFechaSistema() + "",
                        c.getAnuladoRazon(),
                        c.getAnuladoFecha() + "",
                        c.getAnuladoPor()
                )
        ).toList();
    }

    private String getCuenta(int cuentaId,Map<Integer, String> cuentas) {
        String cuenta = cuentas.getOrDefault(cuentaId, null);
        if(isNull(cuenta)){
            return "X";
        }
        return cuenta;
    }
}
