package pe.edu.uni.campusfind.controller;

import pe.edu.uni.campusfind.model.Custodia;
import pe.edu.uni.campusfind.model.Objeto;
import pe.edu.uni.campusfind.service.CustodiaService;

import java.util.List;

public class CustodiaController {
    private final CustodiaService custodiaService;

    public CustodiaController(CustodiaService custodiaService) {
        this.custodiaService = custodiaService;
    }

    public Custodia registrarIngreso(Objeto objeto, String ubicacionFisica) {
        return custodiaService.ingresarObjetoACustodia(objeto, ubicacionFisica);
    }

    public boolean registrarSalida(int idObjeto) {
        return custodiaService.entregarObjeto(idObjeto);
    }

    public Custodia buscarPorObjeto(int idObjeto) {
        return custodiaService.consultarCustodiaPorObjeto(idObjeto);
    }

    public List<Custodia> obtenerInventarioCustodia() {
        return custodiaService.listarCustodias();
    }
}