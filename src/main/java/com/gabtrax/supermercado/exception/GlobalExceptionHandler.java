package com.gabtrax.supermercado.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ProblemDetail noEncontrado(RecursoNoEncontradoException ex){
        return problema(HttpStatus.NOT_FOUND, "Recurso No Encontrado", ex.getMessage());
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ProblemDetail sinStock(StockInsuficienteException ex){
        return problema(HttpStatus.CONFLICT, "Stock insuficiente", ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail integridad(DataIntegrityViolationException ex){
        log.warn("VIolaciion de integridad", ex);
        return problema(HttpStatus.CONFLICT, "Conflicto de datos", "La operacion viola una restricción de la base de datos");
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail inesperado(Exception ex){
        log.error("Error no controlado", ex);
        return problema(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno", "Ocurrio un error inesperado");
    }

    // Errores de @Valid: indica qué campo falló
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {

        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e ->
                errores.putIfAbsent(e.getField(), e.getDefaultMessage()));

        ProblemDetail body = problema(HttpStatus.BAD_REQUEST, "Datos inválidos",
                "Revisa los campos enviados");
        body.setProperty("errores", errores);
        return handleExceptionInternal(ex, body, headers, status, request);
    }

    private ProblemDetail problema(HttpStatus status, String titulo, String detalle){
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, detalle);
        pd.setTitle(titulo);
        String path  = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPath();
        assert path != null;
        pd.setInstance(URI.create(path));
        return pd;
    }
}
