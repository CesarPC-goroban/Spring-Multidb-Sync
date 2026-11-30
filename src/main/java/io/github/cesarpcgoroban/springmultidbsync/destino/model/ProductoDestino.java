package io.github.cesarpcgoroban.springmultidbsync.destino.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos_destino")
@Data
public class ProductoDestino {

    @Id
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "fecha_sincronizacion")
    private LocalDateTime fechaSincronizacion;
}