package cl.ipss.ligadefutbol.controller;

import cl.ipss.ligadefutbol.dto.MarcadorRequest;
import cl.ipss.ligadefutbol.dto.PartidoDTO;
import cl.ipss.ligadefutbol.service.PartidoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/partidos")
public class PartidoController {
    
    private final PartidoService partidoService;
    
    public PartidoController(PartidoService partidoService) {
        this.partidoService = partidoService;
    }
    
    @GetMapping
    public ResponseEntity<List<PartidoDTO>> obtenerPartidosPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        List<PartidoDTO> partidos = partidoService.obtenerPartidosPorFecha(fecha);
        
        if (partidos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(partidos);
    }
    
    @PutMapping("/{id}/marcador")
    public ResponseEntity<?> actualizarMarcador(
            @PathVariable Long id,
            @RequestBody MarcadorRequest marcadorRequest) {
        try {
            PartidoDTO partidoActualizado = partidoService.actualizarMarcador(id, marcadorRequest);
            return ResponseEntity.ok(partidoActualizado);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
