package com.gabtrax.supermercado.producto.dto;

import com.gabtrax.supermercado.producto.Producto;

import java.math.BigDecimal;

public record ProductoResponse (
    Integer id,
    String nombre,
    String categoria,
    BigDecimal precio,
    Integer stock
){
    public static ProductoResponse from (Producto p){
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getCategoria().getNombre(),
                p.getPrecio(),
                p.getStock()
        );
    }
}
