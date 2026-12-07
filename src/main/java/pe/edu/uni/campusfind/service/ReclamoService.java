package pe.edu.uni.campusfind.service;

import pe.edu.uni.campusfind.model.Objeto;
import pe.edu.uni.campusfind.model.Reclamo;
import pe.edu.uni.campusfind.model.Usuario;
import pe.edu.uni.campusfind.repository.ReclamoRepository;
import pe.edu.uni.campusfind.security.SessionManager;

import java.util.List;

public class ReclamoService {
    private final ReclamoRepository reclamoRepository;
    private int contadorId = 1;

    public ReclamoService(ReclamoRepository reclamoRepository) {
        this.reclamoRepository = reclamoRepository;
    }

    public Reclamo crearReclamo(Objeto objeto, String respuestaValidacion) {
        SessionManager sesion = SessionManager.getInstance();
        if (!sesion.haySesionActiva()) {
            System.out.println("Error: Debe iniciar sesión para realizar un reclamo.");
            return null;
        }

        Usuario usuarioActual = sesion.getUsuarioActual();

        if (usuarioActual.getIdUsuario() == objeto.getIdUsuarioPublicador()) {
            System.out.println("Error: No puedes reclamar un objeto que tú mismo publicaste.");
            return null;
        }

        if (respuestaValidacion == null || respuestaValidacion.trim().isEmpty()) {
            System.out.println("Error: Debes ingresar una respuesta de validación.");
            return null;
        }

        for (Reclamo existente : reclamoRepository.listarPorObjeto(objeto.getIdObjeto())) {
            if (existente.getIdUsuarioReclamante() == usuarioActual.getIdUsuario()
                    && !"RECHAZADO".equals(existente.getEstado())) {
                System.out.println("Error: Ya tienes un reclamo activo para este objeto.");
                return null;
            }
        }

        Reclamo nuevoReclamo = new Reclamo(
                contadorId++,
                objeto.getIdObjeto(),
                usuarioActual.getIdUsuario(),
                respuestaValidacion.trim()
        );
        reclamoRepository.guardar(nuevoReclamo);
        return nuevoReclamo;
    }

    public boolean aprobarReclamo(int idReclamo) {
        Reclamo reclamo = reclamoRepository.buscarPorId(idReclamo);
        if (reclamo == null) {
            System.out.println("Error: Reclamo no encontrado.");
            return false;
        }
        reclamo.setEstado("APROBADO");
        reclamoRepository.guardar(reclamo);
        return true;
    }

    public boolean rechazarReclamo(int idReclamo) {
        Reclamo reclamo = reclamoRepository.buscarPorId(idReclamo);
        if (reclamo == null) {
            System.out.println("Error: Reclamo no encontrado.");
            return false;
        }
        reclamo.setEstado("RECHAZADO");
        reclamoRepository.guardar(reclamo);
        return true;
    }

    public List<Reclamo> listarReclamos() {
        return reclamoRepository.listarTodos();
    }
}