package co.edu.poli.modelo;

public class Obra {
    private int id;           // Identificador numérico
    private String titulo;    // Título de la obra
    private String autor;     // Autor
    private int anio;         // Año de creación
    private String tecnica;   // Técnica utilizada

    // Constructor
    public Obra(int id, String titulo, String autor, int anio, String tecnica) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.tecnica = tecnica;
    }

    // Getters y Setters
    public int getId() { // ✅ ESTE ES EL MÉTODO CORRECTO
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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getTecnica() {
        return tecnica;
    }

    public void setTecnica(String tecnica) {
        this.tecnica = tecnica;
    }

    @Override
    public String toString() {
        return "Obra [ID=" + id + ", Título=" + titulo + ", Autor=" + autor +
               ", Año=" + anio + ", Técnica=" + tecnica + "]";
    }
}

