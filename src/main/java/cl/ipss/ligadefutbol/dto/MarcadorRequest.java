package cl.ipss.ligadefutbol.dto;

public class MarcadorRequest {
    
    private Short golesLocal;
    private Short golesVisita;
    
    // Constructors
    public MarcadorRequest() {
    }
    
    public MarcadorRequest(Short golesLocal, Short golesVisita) {
        this.golesLocal = golesLocal;
        this.golesVisita = golesVisita;
    }
    
    // Getters and Setters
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
}
