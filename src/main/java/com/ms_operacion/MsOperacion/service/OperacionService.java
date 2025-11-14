package com.ms_operacion.MsOperacion.service;

import com.ms_operacion.MsOperacion.dto.OperacionDTO;
import com.ms_operacion.MsOperacion.model.Operacion;
import com.ms_operacion.MsOperacion.repository.OperacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OperacionService {
    
    @Autowired
    private OperacionRepository operacionRepository;
    
    public Operacion registrarOperacion(OperacionDTO operacionDTO) {
        Operacion operacion = new Operacion(
            operacionDTO.getIdCliente(),
            operacionDTO.getTipoOperacion(),
            operacionDTO.getTotal()
        );
        return operacionRepository.save(operacion);
    }
}
