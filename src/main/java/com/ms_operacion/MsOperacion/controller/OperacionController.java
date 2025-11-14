package com.ms_operacion.MsOperacion.controller;

import com.ms_operacion.MsOperacion.constants.ApiEndpoints;
import com.ms_operacion.MsOperacion.dto.OperacionDTO;
import com.ms_operacion.MsOperacion.model.Operacion;
import com.ms_operacion.MsOperacion.service.OperacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiEndpoints.OPERACION_PATH)
public class OperacionController {
    
    @Autowired
    private OperacionService operacionService;
    
    @PostMapping(ApiEndpoints.OPERACION_REGISTRAR)
    public ResponseEntity<Operacion> registrarOperacion(@RequestBody OperacionDTO operacionDTO) {
        Operacion operacion = operacionService.registrarOperacion(operacionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(operacion);
    }
}
