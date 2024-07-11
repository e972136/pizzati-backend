package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.CompanyResponse;

import java.util.List;

public interface UsuarioService {
    List<Usuario> getUsuarios();

    List<CompanyResponse> getCompanies();

    int validacion_usuario(String usuario, String password,int cia);



    int getIdUser(String user);
    int getIdUserByCia(String user, int cia);
    Usuario getIdVendedor(int id);

    int comprobacionUsuario(String usuario, String clave, int cia);

    List<Usuario> comprobacionUsuarioTabla(String usuario, String clave);

    Boolean tienePermiso(int idUsuario, int cia, int perm);
}
