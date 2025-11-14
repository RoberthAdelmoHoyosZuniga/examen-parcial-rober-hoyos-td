package com.ms_producto.MsProducto.service;

import com.ms_producto.MsProducto.dto.ProductoDTO;
import java.util.List;

public interface IProductoService {

    ProductoDTO crearProducto(ProductoDTO productoDTO);

    ProductoDTO obtenerProductoPorId(Long idProducto);

    List<ProductoDTO> obtenerTodosLosProductos();

    ProductoDTO actualizarPrecio(Long idProducto, Double nuevoPrecio);

    void eliminarProducto(Long idProducto);
}
