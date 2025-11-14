package com.ms_usuario.MsUsuario.servicio;

import org.springframework.stereotype.Service;
import com.ms_usuario.MsUsuario.repository.UsuarioRepository;
import com.ms_usuario.MsUsuario.model.Usuario;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioServiceImpl(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Usuario save(Usuario usuario) {
        return repository.save(usuario);
    }

    @Override
    public Optional<Usuario> findById(String idUsuario) {
        return repository.findById(idUsuario);
    }

    @Override
    public Optional<Usuario> findByNombre(String nombre) {
        return Optional.ofNullable(repository.findByNombre(nombre));
    }

    @Override
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    @Override
    public Usuario update(String idUsuario, Usuario usuario) {
        return repository.findById(idUsuario).map(existing -> {
            existing.setNombre(usuario.getNombre());
            existing.setClave(usuario.getClave());
            return repository.save(existing);
        }).orElseGet(() -> {
            usuario.setIdUsuario(idUsuario);
            return repository.save(usuario);
        });
    }

    @Override
    public void deleteById(String idUsuario) {
        repository.deleteById(idUsuario);
    }

}
