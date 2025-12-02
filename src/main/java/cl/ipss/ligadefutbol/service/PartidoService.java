package cl.ipss.ligadefutbol.service;

import cl.ipss.ligadefutbol.dto.MarcadorRequest;
import cl.ipss.ligadefutbol.dto.PartidoDTO;
import cl.ipss.ligadefutbol.entity.Partido;
import cl.ipss.ligadefutbol.exception.ResourceNotFoundException;
import cl.ipss.ligadefutbol.repository.PartidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class PartidoService {
    
    private final PartidoRepository partidoRepository;
    
    public PartidoService(PartidoRepository partidoRepository) {
        this.partidoRepository = partidoRepository;
    }
    
    public List<PartidoDTO> obtenerPartidosPorFecha(LocalDate fecha) {
        return partidoRepository.findByFecha(fecha)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public PartidoDTO actualizarMarcador(Long id, MarcadorRequest marcadorRequest) {
        if (id == null) {
            throw new ResourceNotFoundException("El ID del partido no puede ser nulo");
        }
        
        Partido partido = partidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Partido no encontrado con ID: " + id));
        
        partido.setGolesLocal(marcadorRequest.getGolesLocal());
        partido.setGolesVisita(marcadorRequest.getGolesVisita());
        partido.setEstado("JUGADO");
        
        Partido partidoActualizado = partidoRepository.save(partido);
        return convertirADTO(partidoActualizado);
    }
    
    private PartidoDTO convertirADTO(Partido partido) {
        return new PartidoDTO(
                partido.getId(),
                partido.getJornada(),
                partido.getFecha(),
                partido.getHoraInicio(),
                partido.getEquipoLocal().getNombre(),
                partido.getEquipoVisita().getNombre(),
                partido.getGolesLocal(),
                partido.getGolesVisita()
        );
    }
}
