package com.ms_usuario.MsUsuario.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String nombre;
    private String clave;
}
