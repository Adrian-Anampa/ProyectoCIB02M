package pe.edu.uni.campusfind;

import pe.edu.uni.campusfind.controller.CustodiaController;
import pe.edu.uni.campusfind.controller.ReclamoController;
import pe.edu.uni.campusfind.model.Custodia;
import pe.edu.uni.campusfind.model.Objeto;
import pe.edu.uni.campusfind.model.Reclamo;
import pe.edu.uni.campusfind.repository.FakeCustodiaRepository;
import pe.edu.uni.campusfind.repository.FakeReclamoRepository;
import pe.edu.uni.campusfind.repository.FakeUsuarioRepository;
import pe.edu.uni.campusfind.security.SessionManager;
import pe.edu.uni.campusfind.service.AuthService;
import pe.edu.uni.campusfind.service.CustodiaService;
import pe.edu.uni.campusfind.service.ReclamoService;

public class MainTest {
    public static void main(String[] args) {
        // 1. Inicializamos nuestra "base de datos" y el servicio de usuarios
        FakeUsuarioRepository repositorio = new FakeUsuarioRepository();
        AuthService authService = new AuthService(repositorio);
        SessionManager sesion = SessionManager.getInstance();

        System.out.println("--- PRUEBA 1: Login de Administrador por defecto ---");
        boolean loginAdmin = authService.iniciarSesion("admin@uni.edu.pe", "123456");
        System.out.println("¿Login exitoso?: " + loginAdmin);

        if (sesion.haySesionActiva()) {
            System.out.println("Usuario activo: " + sesion.getUsuarioActual().getNombre());
            System.out.println("Rol: " + sesion.getUsuarioActual().getRol());
        }

        sesion.logout(); // Cerramos sesión para la siguiente prueba

        System.out.println("\n--- PRUEBA 2: Registro de nuevo estudiante ---");
        boolean registro = authService.registrarUsuario("Renato", "Arbieto", "renato@uni.edu.pe", "secreta123");
        System.out.println("¿Registro exitoso?: " + registro);

        System.out.println("\n--- PRUEBA 3: Intento de correo duplicado ---");
        boolean registroDuplicado = authService.registrarUsuario("Otro", "Estudiante", "renato@uni.edu.pe", "clave321");
        System.out.println("¿Registro con correo duplicado falló correctamente?: " + !registroDuplicado);

        System.out.println("\n--- PRUEBA 4: Login con el nuevo usuario ---");
        boolean loginNuevo = authService.iniciarSesion("renato@uni.edu.pe", "secreta123");
        System.out.println("¿Login del nuevo usuario exitoso?: " + loginNuevo);

        if (sesion.haySesionActiva()) {
            System.out.println("Bienvenido, " + sesion.getUsuarioActual().getNombre() + " (" + sesion.getUsuarioActual().getRol() + ")");
        }

        // --- PRUEBA 5: Flujo de Custodia y Reclamos ---
        System.out.println("\n--- PRUEBA 5: Custodia y Reclamo ---");
        Objeto objetoPrueba = new Objeto(101, "Módulo de electrónica", 1, "Tiene cables de colores");
        CustodiaService custodiaService = new CustodiaService(new FakeCustodiaRepository());
        ReclamoService reclamoService = new ReclamoService(new FakeReclamoRepository());

        // Ingreso a custodia
        Custodia custodia = custodiaService.ingresarObjetoACustodia(objetoPrueba, "Estante B - Casillero 2");
        System.out.println("Estado inicial en custodia: " + (custodia != null ? custodia.getEstado() : "ERROR"));

        // Reclamo válido (asumiendo usuario activo con ID distinto a 1)
        Reclamo reclamo = reclamoService.crearReclamo(objetoPrueba, "Cables multicolor y etiqueta lateral");
        if (reclamo != null) {
            reclamoService.aprobarReclamo(reclamo.getIdReclamo());
            custodiaService.entregarObjeto(objetoPrueba.getIdObjeto());
            System.out.println("Estado del reclamo: " + reclamo.getEstado());
            System.out.println("Estado final en custodia: " + custodiaService.consultarCustodiaPorObjeto(objetoPrueba.getIdObjeto()).getEstado());
        }

        // --- PRUEBA 6: Controladores de Custodia y Reclamo ---
        System.out.println("\n--- PRUEBA 6: Controladores ---");
        CustodiaController custodiaController = new CustodiaController(custodiaService);
        ReclamoController reclamoController = new ReclamoController(reclamoService);

        Objeto objeto2 = new Objeto(102, "Multímetro digital", 1, "Pantalla retroiluminada azul");
        Custodia c2 = custodiaController.registrarIngreso(objeto2, "Estante A - Casillero 1");
        System.out.println("Ingreso vía controller: " + (c2 != null ? c2.getEstado() : "ERROR"));

        Reclamo r2 = reclamoController.solicitarReclamo(objeto2, "Tiene una marca en la carcasa");
        if (r2 != null) {
            reclamoController.aprobar(r2.getIdReclamo());
            custodiaController.registrarSalida(objeto2.getIdObjeto());
            System.out.println("Reclamo vía controller: " + r2.getEstado());
            System.out.println("Salida vía controller: " + custodiaController.buscarPorObjeto(objeto2.getIdObjeto()).getEstado());
        }
    }
}