package pe.edu.uni.campusfind.repository;

import pe.edu.uni.campusfind.model.Custodia;
import java.util.List;

public interface CustodiaRepository {
    void guardar(Custodia custodia);
    Custodia buscarPorId(int idCustodia);
    Custodia buscarPorObjeto(int idObjeto);
    List<Custodia> listarTodos();
}