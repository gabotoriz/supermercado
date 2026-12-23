package com.gabtrax.supermercado.exception;

public class RecursoNoEncontradoException extends RuntimeException{
    public RecursoNoEncontradoException(String recurso, Integer id){
        super("No existe: "+recurso+" con id: "+id);
    }
}
