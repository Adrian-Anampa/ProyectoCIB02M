package pe.edu.uni.campusfind.repository;

import pe.edu.uni.campusfind.model.Reclamo;
import java.util.List;

public interface ReclamoRepository {
    void guardar(Reclamo reclamo);
    Reclamo buscarPorId(int idReclamo);
    List<Reclamo> listarTodos();
    List<Reclamo> listarPorObjeto(int idObjeto);
}