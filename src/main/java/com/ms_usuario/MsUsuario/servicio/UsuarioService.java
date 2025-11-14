package com.ms_usuario.MsUsuario.servicio;

import com.ms_usuario.MsUsuario.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    Usuario save(Usuario usuario);

    Optional<Usuario> findById(String idUsuario);

    List<Usuario> findAll();

    Optional<Usuario> findByNombre(String nombre);

    Usuario update(String idUsuario, Usuario usuario);

    void deleteById(String idUsuario);

}
