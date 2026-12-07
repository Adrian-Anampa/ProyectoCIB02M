package pe.edu.uni.campusfind.model;

import java.time.LocalDateTime;

public class Custodia {
    private int idCustodia;
    private int idObjeto;
    private String ubicacionFisica; // Ej: "Estante A - Casillero 3"
    private String estado; // "EN_CUSTODIA", "ENTREGADO"
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaSalida;

    public Custodia(int idCustodia, int idObjeto, String ubicacionFisica) {
        this.idCustodia = idCustodia;
        this.idObjeto = idObjeto;
        this.ubicacionFisica = ubicacionFisica;
        this.estado = "EN_CUSTODIA";
        this.fechaIngreso = LocalDateTime.now();
    }

    public int getIdCustodia() { return idCustodia; }
    public int getIdObjeto() { return idObjeto; }
    public String getUbicacionFisica() { return ubicacionFisica; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public LocalDateTime getFechaSalida() { return fechaSalida; }

    public void registrarEntrega() {
        this.estado = "ENTREGADO";
        this.fechaSalida = LocalDateTime.now();
    }
}