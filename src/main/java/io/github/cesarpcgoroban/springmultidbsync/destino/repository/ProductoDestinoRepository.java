package io.github.cesarpcgoroban.springmultidbsync.destino.repository;

import io.github.cesarpcgoroban.springmultidbsync.destino.model.ProductoDestino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoDestinoRepository extends JpaRepository<ProductoDestino, Long> {
}