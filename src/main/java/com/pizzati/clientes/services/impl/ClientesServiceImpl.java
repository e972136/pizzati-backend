package com.pizzati.clientes.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.dao.ClientesRequest;
import com.pizzati.clientes.entity.dao.ClientesResponse;
import com.pizzati.clientes.repository.ClientesRepository;
import com.pizzati.clientes.services.ClientesService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class ClientesServiceImpl implements ClientesService {
    private final ClientesRepository clientesRepository;

    public ClientesServiceImpl(ClientesRepository clientesRepository, ObjectMapper objectMapper) {
        this.clientesRepository = clientesRepository;
        this.objectMapper = objectMapper;
    }

    private final ObjectMapper objectMapper;

    @Override
    public List<ClientesResponse> findAllByCia(int cia) {
        List<Clientes> abc = clientesRepository.findAllByCiaOrderByNombre(cia);
        List<ClientesResponse> cr=abc.stream().map(x->ClientesResponse.of(x.getId(),x.getNombre(),x.getRtn(),x.getIdentidad(),x.getDireccion(),x.getDepartamento(),x.getCiudad(),x.getNumerotelefono(),x.getGira(),x.getExtra(),x.getLimite(),x.getDiaslimite(),x.getCia(),x.getUsuarioingreso(),x.getSaldo())).toList();
        return cr;
    }


//    @Override
//    public Page<ClientesResponse> findAllByCia(int cia, Pageable page) {
//        Page<Clientes> allByCia = clientesRepository.findAllByCia(cia, page);
//        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
//                .cia(act.getCia())
//                .nombre(act.getNombre())
//                .rtn(act.getRtn())
//                .id(act.getId())
//                .usuarioingreso(99).build()
//        );
//        return map;
//    }
//    @Override
//    public ClientesResponse findById(Long id) {
//        Clientes x=clientesRepository.findById(id).get();
//        ClientesResponse cliente = ClientesResponse
//                .builder()
//                .cia(x.getCia())
//                .nombre(x.getNombre())
//                .rtn(x.getRtn())
//                .id(x.getId())
//                .usuarioingreso(99).build();
//        return cliente;
//    }
//
//    @Override
//    public ClientesResponse updateClientes(Long id, ClientesRequest clientesRequest) {
//        Clientes x=clientesRepository.findById(id).get();
//        System.err.println("1\n"+x);
//        if(x==null)
//            return null;
//        x.setNombre(clientesRequest.getNombre());
//        x.setRtn(clientesRequest.getRtn());
//        x.setUsuarioingreso(99);
//        System.err.println("2\n"+x);
//        x = clientesRepository.save(x);
//        ClientesResponse clientesResponse=null;
//
//        try {
//            clientesResponse = objectMapper.readValue(objectMapper.writeValueAsString(x),ClientesResponse.class);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        };
//        return clientesResponse;
//
//    }
//    @Override
//    public ClientesResponse saveClientes(ClientesRequest clientesRequest) {
////        Clientes x=Clientes.of(null,clientesRequest.getNombre(),clientesRequest.getRtn(),clientesRequest.getCia(),99);
//       // x=clientesRepository.save(x);
////        ClientesResponse cliente=ClientesResponse
////                .builder()
////                .cia(x.getCia())
////                .rtn(x.getRtn())
////                .nombre(x.getNombre())
////                .usuarioingreso(99).build();
//        Clientes x=null;
//        try {
//            x=objectMapper.readValue(objectMapper.writeValueAsString(clientesRequest),Clientes.class);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        }
//        //x.setId(65892L);
//        System.out.println(x);
//        x.setUsuarioingreso(99);
//        clientesRepository.save(x);
//        return null;
//    }
//    @Override
//    public void deleteClientes(Long id) {
//        Clientes x=clientesRepository.findById(id).get();
//        if(x==null){
//            System.out.println("Cliente no encontrado");
//            return;
//        }
//        clientesRepository.delete(x);
//    }


}
