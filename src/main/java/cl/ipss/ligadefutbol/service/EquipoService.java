package cl.ipss.ligadefutbol.service;

import cl.ipss.ligadefutbol.dto.EquipoDTO;
import cl.ipss.ligadefutbol.entity.Equipo;
import cl.ipss.ligadefutbol.repository.EquipoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EquipoService {
    
    private final EquipoRepository equipoRepository;
    
    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }
    
    public List<EquipoDTO> obtenerTodosLosEquipos() {
        return equipoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<EquipoDTO> buscarEquiposPorNombre(String nombre) {
        return equipoRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    private EquipoDTO convertirADTO(Equipo equipo) {
        return new EquipoDTO(
                equipo.getId(),
                equipo.getNombre(),
                equipo.getAnioFundacion(),
                equipo.getComunaLocal(),
                equipo.getHistoria()
        );
    }
}
