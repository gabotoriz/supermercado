package com.gabtrax.supermercado.exception;

public class StockInsuficienteException extends RuntimeException{
    public StockInsuficienteException(String producto, int disponible, int solicitado){
        super("Stock insuficiente de %s: disponile: %d, solicitado: %d".formatted(producto, disponible, solicitado));
    }
}
