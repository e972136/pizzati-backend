package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {
    List<Usuario> findByCia(int cia);
  //  @Query(value = "call comprobacion(:in_usuario, :in_password, :out_response); SELECT :out_response;",nativeQuery = true)
   //int respuesta(String in_usuario, String in_password, Integer out_response);
    @Procedure
    int comprobacion(String usuario,String password,int cia);



    Usuario findByUser(String user);
    Usuario findByUserAndCia(String user,int cia);
    Usuario findByCodUser(int id);

    @Procedure
    int comprobacion_usuario(String usuario,String password, int cia);
    @Procedure
    List<Usuario> comprobacion_usuario_tabla(String usuario,String password);
}
