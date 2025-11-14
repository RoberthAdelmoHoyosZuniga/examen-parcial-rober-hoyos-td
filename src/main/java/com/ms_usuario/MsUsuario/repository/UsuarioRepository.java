package com.ms_usuario.MsUsuario.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.ms_usuario.MsUsuario.model.Usuario;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Usuario findByNombre(String nombre);

}
