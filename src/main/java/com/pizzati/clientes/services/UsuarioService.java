package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.CompanyResponse;
import com.pizzati.clientes.repository.Obtener;

import java.util.List;

public interface UsuarioService {
    List<Usuario> getUsuarios();

    List<CompanyResponse> getCompanies();

    int validacion_usuario(String usuario, String password);

    int getIdUser(String user);
    Usuario getIdVendedor(int id);

    int comprobacionUsuario(String usuario, String clave);

    List<Usuario> comprobacionUsuarioTabla(String usuario, String clave);
}
