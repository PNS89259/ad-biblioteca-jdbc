import dao.BibliotecaDAO;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Socio;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        BibliotecaDAO dao = new BibliotecaDAO();

        System.out.println("==================================================");
        System.out.println(" 1. OBTENER LIBROS (con opción de ordenar por título)");
        System.out.println("==================================================");
        List<Libro> libros = dao.obtenerLibros(true);
        for (Libro libro : libros) {
            System.out.println(" - " + libro);
        }

        System.out.println("\n==================================================");
        System.out.println(" 2. INSERTAR NUEVO LIBRO                          ");
        System.out.println("==================================================");
        boolean insertado = dao.insertarLibro(
                "Clean Code",
                "Robert C. Martin",
                "978-01-323-5088-4",
                1,
                "Prentice Hall",
                2008,
                5
        );
        System.out.println(insertado ? "¡Libro insertado correctamente!" : "No se pudo insertar el libro.");

        System.out.println("\n==================================================");
        System.out.println(" 3. ELIMINAR LIBRO (por ID o por Título)          ");
        System.out.println("==================================================");
        boolean eliminadoPorTitulo = dao.eliminarLibro("Clean Code");
        System.out.println("Eliminar por título 'Clean Code': " + (eliminadoPorTitulo ? "Éxito" : "No encontrado"));

        System.out.println("\n==================================================");
        System.out.println(" 4. OBTENER LIBROS POR AUTOR                      ");
        System.out.println("==================================================");
        List<Libro> librosAutor = dao.obtenerLibrosPorAutor("Carlos Ruiz");
        for (Libro l : librosAutor) {
            System.out.println(" -> " + l.getTitulo() + " (" + l.getAutor() + ")");
        }

        System.out.println("\n==================================================");
        System.out.println(" 5. LISTAR SOCIOS CON PRÉSTAMOS                   ");
        System.out.println("==================================================");
        List<Prestamo> prestamosSocios = dao.listarSociosConPrestamos(true);
        for (Prestamo p : prestamosSocios) {
            System.out.println(" " + p);
        }

        System.out.println("\n==================================================");
        System.out.println(" 6. SOCIOS CON LIBRO ESPECÍFICO (por Título/ISBN) ");
        System.out.println("==================================================");
        List<Socio> sociosConLibro = dao.sociosConLibroEspecifico("Cien años de soledad");
        for (Socio socio : sociosConLibro) {
            System.out.println(" Socio: " + socio);
        }

        System.out.println("\n==================================================");
        System.out.println(" 7. ACTUALIZAR DATOS DE UN LIBRO (por ID: 1)      ");
        System.out.println("==================================================");
        boolean actualizado = dao.actualizarLibro(1, "Editorial Actualizada S.A.", 2024, 10);
        System.out.println(actualizado ? "¡Libro actualizado con éxito!" : "No se pudo actualizar el libro.");

        System.out.println("\n==================================================");
        System.out.println(" 8. HISTORIAL DE PRÉSTAMOS DE UN USUARIO (ID: 1)  ");
        System.out.println("==================================================");
        List<Prestamo> historial = dao.historialPrestamosUsuario(1);
        for (Prestamo h : historial) {
            System.out.println(" " + h);
        }

        System.out.println("\n==================================================");
        System.out.println(" 9. CONTAR LIBROS PRESTADOS                       ");
        System.out.println("==================================================");
        int totalPrestados = dao.contarLibrosPrestados();
        System.out.println(" Total de libros prestados actualmente: " + totalPrestados);

        System.out.println("\n==================================================");
        System.out.println(" 10. BUSCAR LIBRO POR ISBN                        ");
        System.out.println("==================================================");
        Libro libroEncontrado = dao.buscarLibroPorIsbn("978-84-415-3000-1");
        if (libroEncontrado != null) {
            System.out.println(" Encontrado: " + libroEncontrado);
        } else {
            System.out.println(" Libro no encontrado.");
        }

        System.out.println("\n==================================================");
        System.out.println(" 11. PRÉSTAMOS VENCIDOS                          ");
        System.out.println("==================================================");
        List<Prestamo> vencidos = dao.listarPrestamosVencidos();
        if (vencidos.isEmpty()) {
            System.out.println(" No hay préstamos vencidos.");
        } else {
            for (Prestamo v : vencidos) {
                System.out.println(" " + v);
            }
        }

        System.out.println("\n==================================================");
        System.out.println(" 12. LIBROS MÁS POPULARES                         ");
        System.out.println("==================================================");
        List<Libro> populares = dao.librosMasPopulares();
        for (Libro pop : populares) {
            System.out.println(" " + pop);
        }
    }
}