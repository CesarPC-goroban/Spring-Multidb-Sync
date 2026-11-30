package io.github.cesarpcgoroban.springmultidbsync.service;

import io.github.cesarpcgoroban.springmultidbsync.destino.model.ProductoDestino;
import io.github.cesarpcgoroban.springmultidbsync.destino.repository.ProductoDestinoRepository;
import io.github.cesarpcgoroban.springmultidbsync.origen.model.ProductoOrigen;
import io.github.cesarpcgoroban.springmultidbsync.origen.repository.ProductoOrigenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SyncService {

    private final ProductoOrigenRepository origenRepository;
    private final ProductoDestinoRepository destinoRepository;

    public int sincronizarProductos() {
        List<ProductoOrigen> pendientes = origenRepository.findBySincronizadoFalse();
        int contador = 0;

        for (ProductoOrigen origen : pendientes) {
            try {
                procesarProductoIndividual(origen);
                contador++;
            } catch (Exception e) {
                log.error("Error sincronizando SKU {}: {}", origen.getSku(), e.getMessage());
            }
        }
        return contador;
    }

    @Transactional("destinoTransactionManager")
    public void procesarProductoIndividual(ProductoOrigen origen) {
        // 1. Copiamos los datos del objeto MariaDB al nuevo objeto PostgreSQL
        ProductoDestino destino = new ProductoDestino();
        destino.setId(origen.getId());
        destino.setSku(origen.getSku());
        destino.setNombre(origen.getNombre());
        destino.setPrecio(origen.getPrecio());
        destino.setFechaSincronizacion(LocalDateTime.now());

        // 2. Guardamos en PostgreSQL usando su mando a distancia
        destinoRepository.save(destino);

        // 3. Marcamos como sincronizado en MariaDB usando su mando a distancia
        origen.setSincronizado(true);
        origenRepository.save(origen);
    }

    public long contarPendientesOrigen() {
        return origenRepository.findBySincronizadoFalse().size();
    }

    public long contarTotalDestino() {
        return destinoRepository.count();
    }
}