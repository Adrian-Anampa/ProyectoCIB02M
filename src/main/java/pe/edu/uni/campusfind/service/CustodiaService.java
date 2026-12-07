package pe.edu.uni.campusfind.service;

import pe.edu.uni.campusfind.model.Custodia;
import pe.edu.uni.campusfind.model.Objeto;
import pe.edu.uni.campusfind.repository.CustodiaRepository;

import java.util.List;

public class CustodiaService {
    private final CustodiaRepository custodiaRepository;
    private int contadorId = 1;

    public CustodiaService(CustodiaRepository custodiaRepository) {
        this.custodiaRepository = custodiaRepository;
    }

    public Custodia ingresarObjetoACustodia(Objeto objeto, String ubicacionFisica) {
        if (objeto == null) {
            System.out.println("Error: El objeto no puede ser nulo.");
            return null;
        }
        if (ubicacionFisica == null || ubicacionFisica.trim().isEmpty()) {
            System.out.println("Error: Debe especificar la ubicación física en custodia.");
            return null;
        }

        Custodia existente = custodiaRepository.buscarPorObjeto(objeto.getIdObjeto());
        if (existente != null && "EN_CUSTODIA".equals(existente.getEstado())) {
            System.out.println("Error: Este objeto ya se encuentra en custodia.");
            return null;
        }

        Custodia nuevaCustodia = new Custodia(
                contadorId++,
                objeto.getIdObjeto(),
                ubicacionFisica.trim()
        );
        custodiaRepository.guardar(nuevaCustodia);
        return nuevaCustodia;
    }

    public boolean entregarObjeto(int idObjeto) {
        Custodia custodia = custodiaRepository.buscarPorObjeto(idObjeto);
        if (custodia == null) {
            System.out.println("Error: No se encontró registro de custodia para el objeto.");
            return false;
        }
        if ("ENTREGADO".equals(custodia.getEstado())) {
            System.out.println("Aviso: El objeto ya fue entregado anteriormente.");
            return false;
        }

        custodia.registrarEntrega();
        custodiaRepository.guardar(custodia);
        return true;
    }

    public Custodia consultarCustodiaPorObjeto(int idObjeto) {
        return custodiaRepository.buscarPorObjeto(idObjeto);
    }

    public List<Custodia> listarCustodias() {
        return custodiaRepository.listarTodos();
    }
}