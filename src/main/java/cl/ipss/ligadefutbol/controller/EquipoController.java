package cl.ipss.ligadefutbol.controller;

import cl.ipss.ligadefutbol.dto.EquipoDTO;
import cl.ipss.ligadefutbol.service.EquipoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {
    
    private final EquipoService equipoService;
    
    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }
    
    @GetMapping
    public ResponseEntity<List<EquipoDTO>> obtenerTodosLosEquipos() {
        List<EquipoDTO> equipos = equipoService.obtenerTodosLosEquipos();
        return ResponseEntity.ok(equipos);
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<EquipoDTO>> buscarEquiposPorNombre(@RequestParam String nombre) {
        List<EquipoDTO> equipos = equipoService.buscarEquiposPorNombre(nombre);
        
        if (equipos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(equipos);
    }
}
