package pe.edu.uni.campusfind.repository;

import pe.edu.uni.campusfind.model.Reclamo;
import java.util.ArrayList;
import java.util.List;

public class FakeReclamoRepository implements ReclamoRepository {
    private final List<Reclamo> reclamos = new ArrayList<>();

    @Override
    public void guardar(Reclamo reclamo) {
        for (int i = 0; i < reclamos.size(); i++) {
            if (reclamos.get(i).getIdReclamo() == reclamo.getIdReclamo()) {
                reclamos.set(i, reclamo);
                return;
            }
        }
        reclamos.add(reclamo);
    }

    @Override
    public Reclamo buscarPorId(int idReclamo) {
        for (Reclamo r : reclamos) {
            if (r.getIdReclamo() == idReclamo) {
                return r;
            }
        }
        return null;
    }

    @Override
    public List<Reclamo> listarTodos() {
        return new ArrayList<>(reclamos);
    }

    @Override
    public List<Reclamo> listarPorObjeto(int idObjeto) {
        List<Reclamo> resultado = new ArrayList<>();
        for (Reclamo r : reclamos) {
            if (r.getIdObjeto() == idObjeto) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}