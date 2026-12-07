package pe.edu.uni.campusfind.model;

import java.time.LocalDateTime;

public class Reclamo {
    private int idReclamo;
    private int idObjeto;
    private int idUsuarioReclamante;
    private String respuestaValidacion;
    private String estado; // "PENDIENTE", "APROBADO", "RECHAZADO"
    private LocalDateTime fechaReclamo;

    public Reclamo(int idReclamo, int idObjeto, int idUsuarioReclamante, String respuestaValidacion) {
        this.idReclamo = idReclamo;
        this.idObjeto = idObjeto;
        this.idUsuarioReclamante = idUsuarioReclamante;
        this.respuestaValidacion = respuestaValidacion;
        this.estado = "PENDIENTE";
        this.fechaReclamo = LocalDateTime.now();
    }

    public int getIdReclamo() { return idReclamo; }
    public int getIdObjeto() { return idObjeto; }
    public int getIdUsuarioReclamante() { return idUsuarioReclamante; }
    public String getRespuestaValidacion() { return respuestaValidacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDateTime getFechaReclamo() { return fechaReclamo; }
}