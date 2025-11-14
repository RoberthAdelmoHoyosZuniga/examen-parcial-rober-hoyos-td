package com.ms_operacion.MsOperacion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "operaciones")
public class Operacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOperacion;
    
    @Column(nullable = false)
    private Long idCliente;
    
    @Column(nullable = false, length = 50)
    private String tipoOperacion;
    
    @Column(nullable = false)
    private Double total;
    
    public Operacion() {
    }
    
    public Operacion(Long idCliente, String tipoOperacion, Double total) {
        this.idCliente = idCliente;
        this.tipoOperacion = tipoOperacion;
        this.total = total;
    }
    
    public Long getIdOperacion() {
        return idOperacion;
    }
    
    public void setIdOperacion(Long idOperacion) {
        this.idOperacion = idOperacion;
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
