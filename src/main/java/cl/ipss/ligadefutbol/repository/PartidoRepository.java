package cl.ipss.ligadefutbol.repository;

import cl.ipss.ligadefutbol.entity.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {
    
    List<Partido> findByFecha(LocalDate fecha);
}
