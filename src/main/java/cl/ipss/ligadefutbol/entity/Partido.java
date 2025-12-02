package cl.ipss.ligadefutbol.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "partidos")
public class Partido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "liga_id", nullable = false)
    private Liga liga;
    
    @Column(nullable = false)
    private Short jornada;
    
    @Column(nullable = false)
    private LocalDate fecha;
    
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;
    
    @ManyToOne
    @JoinColumn(name = "equipo_local_id", nullable = false)
    private Equipo equipoLocal;
    
    @ManyToOne
    @JoinColumn(name = "equipo_visita_id", nullable = false)
    private Equipo equipoVisita;
    
    @Column(name = "goles_local")
    private Short golesLocal;
    
    @Column(name = "goles_visita")
    private Short golesVisita;
    
    @Column(length = 20)
    private String estado = "PROGRAMADO";
    
    // Constructors
    public Partido() {
    }
    
    public Partido(Liga liga, Short jornada, LocalDate fecha, LocalTime horaInicio, 
                   Equipo equipoLocal, Equipo equipoVisita) {
        this.liga = liga;
        this.jornada = jornada;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.equipoLocal = equipoLocal;
        this.equipoVisita = equipoVisita;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Liga getLiga() {
        return liga;
    }
    
    public void setLiga(Liga liga) {
        this.liga = liga;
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
    
    public LocalTime getHoraInicio() {
        return horaInicio;
    }
    
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }
    
    public Equipo getEquipoLocal() {
        return equipoLocal;
    }
    
    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }
    
    public Equipo getEquipoVisita() {
        return equipoVisita;
    }
    
    public void setEquipoVisita(Equipo equipoVisita) {
        this.equipoVisita = equipoVisita;
    }
    
    public Short getGolesLocal() {
        return golesLocal;
    }
    
    public void setGolesLocal(Short golesLocal) {
        this.golesLocal = golesLocal;
    }
    
    public Short getGolesVisita() {
        return golesVisita;
    }
    
    public void setGolesVisita(Short golesVisita) {
        this.golesVisita = golesVisita;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
