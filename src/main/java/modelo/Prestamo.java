package modelo;

import java.time.LocalDate;

public class Prestamo {
    private int id;
    private int libroId;
    private int socioId;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionLimite;
    private LocalDate fechaDevolucionReal;
    private boolean devuelto;

    public Prestamo() {}

    public Prestamo(int id, int libroId, int socioId, LocalDate fechaPrestamo, LocalDate fechaDevolucionLimite, LocalDate fechaDevolucionReal, boolean devuelto) {
        this.id = id;
        this.libroId = libroId;
        this.socioId = socioId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionLimite = fechaDevolucionLimite;
        this.fechaDevolucionReal = fechaDevolucionReal;
        this.devuelto = devuelto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getLibroId() { return libroId; }
    public void setLibroId(int libroId) { this.libroId = libroId; }

    public int getSocioId() { return socioId; }
    public void setSocioId(int socioId) { this.socioId = socioId; }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaDevolucionLimite() { return fechaDevolucionLimite; }
    public void setFechaDevolucionLimite(LocalDate fechaDevolucionLimite) { this.fechaDevolucionLimite = fechaDevolucionLimite; }

    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) { this.fechaDevolucionReal = fechaDevolucionReal; }

    public boolean isDevuelto() { return devuelto; }
    public void setDevuelto(boolean devuelto) { this.devuelto = devuelto; }

    @Override
    public String toString() {
        return "Prestamo{" + "id=" + id + ", libroId=" + libroId + ", socioId=" + socioId +
                ", fechaPrestamo=" + fechaPrestamo + ", limite=" + fechaDevolucionLimite +
                ", devuelto=" + devuelto + '}';
    }
}