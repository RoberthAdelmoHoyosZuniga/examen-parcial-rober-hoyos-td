package com.ms_producto.MsProducto.controller;

import com.ms_producto.MsProducto.config.ApiConstants;
import com.ms_producto.MsProducto.dto.ActualizarPrecioDTO;
import com.ms_producto.MsProducto.dto.ProductoDTO;
import com.ms_producto.MsProducto.service.IProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping(ApiConstants.API_BASE_PATH)
@AllArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Productos", description = "Endpoints para la gestión de productos")
public class ProductoController {

    private final IProductoService productoService;

    @PostMapping(ApiConstants.PRODUCTOS_CREATE)
    @Operation(summary = "Crear un nuevo producto", description = "Crea un nuevo producto en la base de datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO productoDTO) {
        ProductoDTO productoCreado = productoService.crearProducto(productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoCreado);
    }

    @GetMapping(ApiConstants.PRODUCTOS_GET_BY_ID)
    @Operation(summary = "Obtener producto por ID", description = "Obtiene los detalles de un producto específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<ProductoDTO> obtenerProductoPorId(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable(ApiConstants.PARAM_ID_PRODUCTO) Long idProducto) {
        ProductoDTO producto = productoService.obtenerProductoPorId(idProducto);
        return ResponseEntity.ok(producto);
    }

    @GetMapping(ApiConstants.PRODUCTOS_GET_ALL)
    @Operation(summary = "Listar todos los productos", description = "Obtiene la lista completa de todos los productos")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida exitosamente")
    public ResponseEntity<?> obtenerTodosLosProductos() {
        return ResponseEntity.ok(productoService.obtenerTodosLosProductos());
    }

    @PatchMapping(ApiConstants.PRODUCTOS_UPDATE_PRICE)
    @Operation(summary = "Actualizar precio del producto", description = "Actualiza el precio de un producto específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Precio actualizado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
        public ResponseEntity<ProductoDTO> actualizarPrecio(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable(ApiConstants.PARAM_ID_PRODUCTO) Long idProducto,
                        @Valid @RequestBody ActualizarPrecioDTO actualizarPrecioDTO) {
                ProductoDTO productoActualizado = productoService.actualizarPrecio(idProducto, actualizarPrecioDTO.getPrecio());
        return ResponseEntity.ok(productoActualizado);
    }

    @DeleteMapping(ApiConstants.PRODUCTOS_DELETE)
    @Operation(summary = "Eliminar producto", description = "Elimina un producto de la base de datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Void> eliminarProducto(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable(ApiConstants.PARAM_ID_PRODUCTO) Long idProducto) {
        productoService.eliminarProducto(idProducto);
        return ResponseEntity.noContent().build();
    }
}
