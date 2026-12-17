package modelo;

public class Estanteria {
    private int id;
    private String codigo;
    private int bibliotecaId;

    public Estanteria() {}

    public Estanteria(int id, String codigo, int bibliotecaId) {
        this.id = id;
        this.codigo = codigo;
        this.bibliotecaId = bibliotecaId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getBibliotecaId() { return bibliotecaId; }
    public void setBibliotecaId(int bibliotecaId) { this.bibliotecaId = bibliotecaId; }

    @Override
    public String toString() {
        return "Estanteria{" + "id=" + id + ", codigo='" + codigo + '\'' + ", bibliotecaId=" + bibliotecaId + '}';
    }
}