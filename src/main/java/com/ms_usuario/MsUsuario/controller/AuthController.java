package com.ms_usuario.MsUsuario.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ms_usuario.MsUsuario.config.ApiRoutes;
import com.ms_usuario.MsUsuario.dto.LoginRequest;
import com.ms_usuario.MsUsuario.dto.LoginResponse;
import com.ms_usuario.MsUsuario.model.Usuario;
import com.ms_usuario.MsUsuario.servicio.UsuarioService;

import java.util.Optional;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping(ApiRoutes.AUTH)
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping(ApiRoutes.LOGIN)
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        Optional<Usuario> opt = usuarioService.findByNombre(req.getNombre());
        if (opt.isPresent() && opt.get().getClave() != null && opt.get().getClave().equals(req.getClave())) {
            Usuario u = opt.get();
            LoginResponse resp = new LoginResponse(u.getIdUsuario(), u.getNombre(), "Login successful");
            return ResponseEntity.ok(resp);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

}
