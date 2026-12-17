package modelo;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int estanteriaId;
    private String editorial;
    private int anioPublicacion;
    private int copiasDisponibles;

    public Libro() {}

    public Libro(int id, String titulo, String autor, String isbn, int estanteriaId, String editorial, int anioPublicacion, int copiasDisponibles) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.estanteriaId = estanteriaId;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.copiasDisponibles = copiasDisponibles;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getEstanteriaId() { return estanteriaId; }
    public void setEstanteriaId(int estanteriaId) { this.estanteriaId = estanteriaId; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    public int getCopiasDisponibles() { return copiasDisponibles; }
    public void setCopiasDisponibles(int copiasDisponibles) { this.copiasDisponibles = copiasDisponibles; }

    @Override
    public String toString() {
        return "Libro{" + "id=" + id + ", titulo='" + titulo + '\'' + ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' + ", editorial='" + editorial + '\'' +
                ", anio=" + anioPublicacion + ", copias=" + copiasDisponibles + '}';
    }
}