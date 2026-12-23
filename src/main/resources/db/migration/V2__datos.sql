INSERT INTO categorias (nombre) VALUES
                                    ('Lácteos'), ('Bebidas'), ('Panadería'), ('Limpieza'), ('Mascotas');

INSERT INTO productos (nombre, categoria_id, precio, stock) VALUES
                                                                ('Leche 1L', 1, 28, 50),
                                                                ('Yogur', 1, 18, 8),
                                                                ('Refresco 2L', 2, 35, 40),
                                                                ('Agua 1.5L', 2, 15, 100),
                                                                ('Pan de caja', 3, 45, 5),
                                                                ('Detergente', 4, 90, 20),
                                                                ('Cloro', 4, 22, 30);

INSERT INTO sucursales (nombre) VALUES ('Centro'), ('Norte'), ('Sur');

INSERT INTO ventas (sucursal_id, fecha, metodo_pago) VALUES
                                                         (1, '2026-11-05', 'efectivo'),
                                                         (1, '2026-11-18', 'tarjeta'),
                                                         (2, '2026-11-25', 'efectivo'),
                                                         (2, '2026-12-02', 'tarjeta'),
                                                         (1, '2026-12-10', 'tarjeta'),
                                                         (2, '2026-12-15', 'efectivo');

INSERT INTO detalle_ventas VALUES
                               (1,1,2,28), (1,5,1,45),
                               (2,3,3,35), (2,6,1,90),
                               (3,4,6,15),
                               (4,1,4,28), (4,2,5,18),
                               (5,6,2,90), (5,3,2,35),
                               (6,5,2,45), (6,1,1,28);