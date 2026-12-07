package pe.edu.uni.campusfind.repository;

import pe.edu.uni.campusfind.model.Custodia;
import java.util.ArrayList;
import java.util.List;

public class FakeCustodiaRepository implements CustodiaRepository {
    private final List<Custodia> registros = new ArrayList<>();

    @Override
    public void guardar(Custodia custodia) {
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getIdCustodia() == custodia.getIdCustodia()) {
                registros.set(i, custodia);
                return;
            }
        }
        registros.add(custodia);
    }

    @Override
    public Custodia buscarPorId(int idCustodia) {
        for (Custodia c : registros) {
            if (c.getIdCustodia() == idCustodia) {
                return c;
            }
        }
        return null;
    }

    @Override
    public Custodia buscarPorObjeto(int idObjeto) {
        for (Custodia c : registros) {
            if (c.getIdObjeto() == idObjeto) {
                return c;
            }
        }
        return null;
    }

    @Override
    public List<Custodia> listarTodos() {
        return new ArrayList<>(registros);
    }
}