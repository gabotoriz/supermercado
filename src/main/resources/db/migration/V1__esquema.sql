CREATE TABLE categorias (
                            id     int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            nombre varchar(50) NOT NULL UNIQUE
);

CREATE TABLE productos (
                           id           int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           nombre       varchar(80) NOT NULL,
                           categoria_id int NOT NULL REFERENCES categorias(id),
                           precio       numeric(10,2) NOT NULL CHECK (precio > 0),
                           stock        int NOT NULL CHECK (stock >= 0)
);

CREATE TABLE sucursales (
                            id     int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            nombre varchar(50) NOT NULL
);

CREATE TABLE ventas (
                        id          int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        sucursal_id int NOT NULL REFERENCES sucursales(id),
                        fecha       date NOT NULL,
                        metodo_pago varchar(20) NOT NULL CHECK (metodo_pago IN ('efectivo','tarjeta'))
);

CREATE TABLE detalle_ventas (
                                venta_id        int NOT NULL REFERENCES ventas(id),
                                producto_id     int NOT NULL REFERENCES productos(id),
                                cantidad        int NOT NULL CHECK (cantidad > 0),
                                precio_unitario numeric(10,2) NOT NULL,
                                PRIMARY KEY (venta_id, producto_id)
);