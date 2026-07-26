package Modelo;

/**
 * Clase abstracta que representa un contenido multimedia en StreamFlow.
 * Aplica OCP: nuevos tipos de contenido extienden esta clase sin modificar código existente.
 * Aplica LSP: cualquier subclase puede usarse donde se espere un Contenido.
 */
public abstract class Contenido implements IReproducible, IDescriptible {
    protected int id;
    protected String titulo;
    protected String genero;
    protected int duracion; // en minutos
    protected String calidad; // 4K, HD, SD
    protected String descripcion;
    protected int anioLanzamiento;
    protected String tipo;
    
    public Contenido(String titulo, String genero, int duracion, String calidad, 
                     String descripcion, int anioLanzamiento) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.calidad = calidad;
        this.descripcion = descripcion;
        this.anioLanzamiento = anioLanzamiento;
        this.tipo = definirTipo();
    }
    
    // Métodos abstractos - Polimorfismo
    @Override
    public abstract String reproducir();
    
    @Override
    public abstract String obtenerDetalles();
    
    protected abstract String definirTipo();
    
    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getCalidad() {
        return calidad;
    }

    public void setCalidad(String calidad) {
        this.calidad = calidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getTipo() {
        return tipo;
    }
}
