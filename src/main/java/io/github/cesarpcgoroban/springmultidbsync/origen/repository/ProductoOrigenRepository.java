package io.github.cesarpcgoroban.springmultidbsync.origen.repository;

import io.github.cesarpcgoroban.springmultidbsync.origen.model.ProductoOrigen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoOrigenRepository extends JpaRepository<ProductoOrigen, Long> {
    List<ProductoOrigen> findBySincronizadoFalse();
}