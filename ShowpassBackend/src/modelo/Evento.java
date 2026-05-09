package model;

public class Evento {

    private int id;
    private String departamento;
    private String municipio;
    private String tipoSilleteria;
    private double valor;
    private String fechaInicio;
    private String fechaFin;

    public Evento() {
    }

    public Evento(String departamento, String municipio, String tipoSilleteria,
                  double valor, String fechaInicio, String fechaFin) {
        this.departamento = departamento;
        this.municipio = municipio;
        this.tipoSilleteria = tipoSilleteria;
        this.valor = valor;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getTipoSilleteria() {
        return tipoSilleteria;
    }

    public void setTipoSilleteria(String tipoSilleteria) {
        this.tipoSilleteria = tipoSilleteria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }
}