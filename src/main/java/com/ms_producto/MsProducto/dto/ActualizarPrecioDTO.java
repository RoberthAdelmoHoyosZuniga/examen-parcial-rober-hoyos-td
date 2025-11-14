package com.ms_producto.MsProducto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO para actualizar el precio de un producto")
public class ActualizarPrecioDTO {

    @Schema(description = "Nuevo precio del producto", example = "1299.99")
    @NotNull(message = "El nuevoPrecio no puede ser nulo")
    private Double precio;
}
