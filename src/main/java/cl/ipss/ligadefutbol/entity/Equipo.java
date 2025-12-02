package cl.ipss.ligadefutbol.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "equipos")
public class Equipo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String nombre;
    
    @Column(name = "anio_fundacion", nullable = false)
    private Short anioFundacion;
    
    @Column(name = "comuna_local", nullable = false, length = 80)
    private String comunaLocal;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String historia;
    
    @ManyToMany(mappedBy = "equipos")
    private Set<Liga> ligas = new HashSet<>();
    
    // Constructors
    public Equipo() {
    }
    
    public Equipo(String nombre, Short anioFundacion, String comunaLocal, String historia) {
        this.nombre = nombre;
        this.anioFundacion = anioFundacion;
        this.comunaLocal = comunaLocal;
        this.historia = historia;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public Short getAnioFundacion() {
        return anioFundacion;
    }
    
    public void setAnioFundacion(Short anioFundacion) {
        this.anioFundacion = anioFundacion;
    }
    
    public String getComunaLocal() {
        return comunaLocal;
    }
    
    public void setComunaLocal(String comunaLocal) {
        this.comunaLocal = comunaLocal;
    }
    
    public String getHistoria() {
        return historia;
    }
    
    public void setHistoria(String historia) {
        this.historia = historia;
    }
    
    public Set<Liga> getLigas() {
        return ligas;
    }
    
    public void setLigas(Set<Liga> ligas) {
        this.ligas = ligas;
    }
}
