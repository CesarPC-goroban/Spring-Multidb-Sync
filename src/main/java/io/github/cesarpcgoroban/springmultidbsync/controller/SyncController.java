package io.github.cesarpcgoroban.springmultidbsync.controller;

import io.github.cesarpcgoroban.springmultidbsync.service.SyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class SyncController {

    private final SyncService syncService;

    @PostMapping("/sync")
    public ResponseEntity<Map<String, Object>> ejecutarSincronizacion() {
        int sincronizados = syncService.sincronizarProductos();

        return ResponseEntity.ok(Map.of(
                "estado", "OK",
                "mensaje", "Sincronización completada",
                "registrosSincronizados", sincronizados,
                "timestamp", LocalDateTime.now()
        ));
    }

    @GetMapping("/estado")
    public ResponseEntity<Map<String, Object>> obtenerEstado() {
        long pendientesMariaDb = syncService.contarPendientesOrigen();
        long totalPostgres = syncService.contarTotalDestino();

        return ResponseEntity.ok(Map.of(
                "pendientesEnOrigen", pendientesMariaDb,
                "totalEnDestino", totalPostgres,
                "timestamp", LocalDateTime.now()
        ));
    }
}