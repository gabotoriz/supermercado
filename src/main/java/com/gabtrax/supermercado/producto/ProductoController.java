package com.gabtrax.supermercado.producto;

import com.gabtrax.supermercado.producto.dto.ProductoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService service;
    @GetMapping
    public List<ProductoResponse> listar(@RequestParam(required = false)Integer stockMax){
        return service.listar(stockMax);
    }
    @GetMapping("/sin-ventas")
    public List<ProductoResponse> sinVentas(){
        return service.sinVentas();
    }
}
