package com.ms_producto.MsProducto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO de Producto con información completa")
public class ProductoDTO {

    @Schema(description = "ID único del producto", example = "1")
    private Long idProducto;

    @Schema(description = "Nombre del producto", example = "Laptop")
    private String nombre;

    @Schema(description = "Precio del producto", example = "999.99")
    private Double precio;
}
