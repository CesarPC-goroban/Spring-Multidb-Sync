CREATE TABLE IF NOT EXISTS productos_destino (
                                                 id BIGINT PRIMARY KEY,
                                                 sku VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    precio NUMERIC(10, 2) NOT NULL,
    fecha_sincronizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );