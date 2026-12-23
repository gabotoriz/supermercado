package com.gabtrax.supermercado.producto;

import com.gabtrax.supermercado.exception.RecursoNoEncontradoException;
import com.gabtrax.supermercado.producto.dto.ProductoResponse;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductoService {
    private final ProductoRepository repository;
    public ProductoResponse buscarPorId(Integer id){
        return repository.findById(id).map(ProductoResponse::from).orElseThrow(() -> new RecursoNoEncontradoException("producto", id));
    }

    public List<ProductoResponse> listar (Integer stockMax){
        List<Producto> productos = stockMax == null ? repository.findAllByOrderByIdAsc()
                :repository.findByStockLessThanEqualOrderByStockAsc(stockMax);
        return productos.stream().map(ProductoResponse::from).toList();
    }

    public List<ProductoResponse> sinVentas(){
        return repository.findSinVentas().stream().map(ProductoResponse::from).toList();
    }
}
