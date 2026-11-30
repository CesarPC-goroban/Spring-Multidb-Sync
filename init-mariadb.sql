CREATE TABLE IF NOT EXISTS productos (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         sku VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    sincronizado BOOLEAN DEFAULT FALSE,
    actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    );

INSERT INTO productos (sku, nombre, precio) VALUES
                                                ('SKU-001', 'Teclado Mecánico RGB', 89.99),
                                                ('SKU-002', 'Ratón Inalámbrico Pro', 45.50),
                                                ('SKU-003', 'Monitor 27 pulgadas 4K', 320.00);