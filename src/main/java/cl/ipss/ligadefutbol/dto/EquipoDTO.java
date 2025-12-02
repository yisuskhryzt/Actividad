package cl.ipss.ligadefutbol.dto;

public class EquipoDTO {
    
    private Long id;
    private String nombre;
    private Short anioFundacion;
    private String comunaLocal;
    private String historia;
    
    // Constructors
    public EquipoDTO() {
    }
    
    public EquipoDTO(Long id, String nombre, Short anioFundacion, String comunaLocal, String historia) {
        this.id = id;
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
}
