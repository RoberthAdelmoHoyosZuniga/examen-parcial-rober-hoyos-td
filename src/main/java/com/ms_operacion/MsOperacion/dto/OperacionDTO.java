package com.ms_operacion.MsOperacion.dto;

public class OperacionDTO {
    private Long idCliente;
    private String tipoOperacion;
    private Double total;
    
    public OperacionDTO() {
    }
    
    public OperacionDTO(Long idCliente, String tipoOperacion, Double total) {
        this.idCliente = idCliente;
        this.tipoOperacion = tipoOperacion;
        this.total = total;
    }
    
    public Long getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getTipoOperacion() {
        return tipoOperacion;
    }
    
    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }
    
    public Double getTotal() {
        return total;
    }
    
    public void setTotal(Double total) {
        this.total = total;
    }
}
