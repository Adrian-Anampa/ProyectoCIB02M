package pe.edu.uni.campusfind.controller;

import pe.edu.uni.campusfind.model.Objeto;
import pe.edu.uni.campusfind.model.Reclamo;
import pe.edu.uni.campusfind.service.ReclamoService;

import java.util.List;

public class ReclamoController {
    private final ReclamoService reclamoService;

    public ReclamoController(ReclamoService reclamoService) {
        this.reclamoService = reclamoService;
    }

    public Reclamo solicitarReclamo(Objeto objeto, String respuestaValidacion) {
        return reclamoService.crearReclamo(objeto, respuestaValidacion);
    }

    public boolean aprobar(int idReclamo) {
        return reclamoService.aprobarReclamo(idReclamo);
    }

    public boolean rechazar(int idReclamo) {
        return reclamoService.rechazarReclamo(idReclamo);
    }

    public List<Reclamo> obtenerTodos() {
        return reclamoService.listarReclamos();
    }
}