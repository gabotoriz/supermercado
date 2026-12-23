package com.gabtrax.supermercado.producto;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    @EntityGraph(attributePaths = "categoria")
    List<Producto> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "categoria")
    List<Producto> findByStockLessThanEqualOrderByStockAsc(Integer stockMax);

    @Query(value = """
    SELECT p.* FROM productos p
        WHERE NOT EXISTS (
            SELECT 1 FROM DETALLE_VENTAS d WHERE d.producto_id = p.id
            )
        ORDER BY p.id
    """, nativeQuery = true)
    List<Producto> findSinVentas();

    List<Producto> id(Integer id);
}
