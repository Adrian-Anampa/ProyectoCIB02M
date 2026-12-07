package pe.edu.uni.campusfind.model;

public class Objeto {
    private int idObjeto;
    private String nombre;
    private int idUsuarioPublicador;
    private String preguntaValidacion; // La pregunta secreta para comprobar propiedad

    public Objeto(int idObjeto, String nombre, int idUsuarioPublicador, String preguntaValidacion) {
        this.idObjeto = idObjeto;
        this.nombre = nombre;
        this.idUsuarioPublicador = idUsuarioPublicador;
        this.preguntaValidacion = preguntaValidacion;
    }

    public int getIdObjeto() { return idObjeto; }
    public String getNombre() { return nombre; }
    public int getIdUsuarioPublicador() { return idUsuarioPublicador; }
    public String getPreguntaValidacion() { return preguntaValidacion; }
}