package cl.ipss.ligadefutbol.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public class PartidoDTO {
    
    private Long id;
    private Short jornada;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;
    
    @JsonFormat(pattern = "HH:mm")
    private LocalTime hora;
    
    private String equipoLocal;
    private String equipoVisita;
    private String marcador;
    
    // Constructors
    public PartidoDTO() {
    }
    
    public PartidoDTO(Long id, Short jornada, LocalDate fecha, LocalTime hora, 
                      String equipoLocal, String equipoVisita, Short golesLocal, Short golesVisita) {
        this.id = id;
        this.jornada = jornada;
        this.fecha = fecha;
        this.hora = hora;
        this.equipoLocal = equipoLocal;
        this.equipoVisita = equipoVisita;
        
        if (golesLocal != null && golesVisita != null) {
            this.marcador = golesLocal + " - " + golesVisita;
        } else {
            this.marcador = null;
        }
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Short getJornada() {
        return jornada;
    }
    
    public void setJornada(Short jornada) {
        this.jornada = jornada;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public LocalTime getHora() {
        return hora;
    }
    
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    
    public String getEquipoLocal() {
        return equipoLocal;
    }
    
    public void setEquipoLocal(String equipoLocal) {
        this.equipoLocal = equipoLocal;
    }
    
    public String getEquipoVisita() {
        return equipoVisita;
    }
    
    public void setEquipoVisita(String equipoVisita) {
        this.equipoVisita = equipoVisita;
    }
    
    public String getMarcador() {
        return marcador;
    }
    
    public void setMarcador(String marcador) {
        this.marcador = marcador;
    }
}
