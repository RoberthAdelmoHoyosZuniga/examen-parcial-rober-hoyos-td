package com.ms_producto.MsProducto.config;

public class ApiConstants {

    public static final String API_VERSION = "/api";
    public static final String API_BASE_PATH = API_VERSION + "/producto";

    // Endpoints de Producto
    public static final String PRODUCTOS_GET_ALL = "";
    public static final String PRODUCTOS_GET_BY_ID = "/{idProducto}";
    public static final String PRODUCTOS_CREATE = "";
    public static final String PRODUCTOS_UPDATE_PRICE = "actualizarprecio/{idProducto}";
    public static final String PRODUCTOS_DELETE = "/{idProducto}";

    // Parámetros
    public static final String PARAM_ID_PRODUCTO = "idProducto";

    private ApiConstants() {
        // Constructor privado para evitar instanciación
    }
}
