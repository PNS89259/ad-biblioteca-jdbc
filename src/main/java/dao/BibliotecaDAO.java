package dao;

import conexion.ConexionBD;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Socio;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaDAO {

    // ==========================================
    // 1. OBTENER LIBROS
    // ==========================================
    public List<Libro> obtenerLibros(boolean ordenarPorTitulo) {
        String sql = "SELECT id, titulo, autor, isbn, estanteria_id, editorial, anio_publicacion, copias_disponibles FROM tlibros";
        if (ordenarPorTitulo) {
            sql += " ORDER BY titulo ASC";
        }

        List<Libro> libros = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                libros.add(mapearLibro(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }

    // ==========================================
    // 2. INSERTAR LIBRO
    // ==========================================
    public boolean insertarLibro(String titulo, String autor, String isbn, int estanteriaId, String editorial, int anio, int copias) {
        String sql = "INSERT INTO tlibros (titulo, autor, isbn, estanteria_id, editorial, anio_publicacion, copias_disponibles) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setString(3, isbn);
            pstmt.setInt(4, estanteriaId);
            pstmt.setString(5, editorial);
            pstmt.setInt(6, anio);
            pstmt.setInt(7, copias);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================================
    // 3. ELIMINAR LIBRO (Sobrecargado: por ID o por Título)
    // ==========================================
    public boolean eliminarLibro(int id) {
        String sql = "DELETE FROM tlibros WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarLibro(String titulo) {
        String sql = "DELETE FROM tlibros WHERE titulo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================================
    // 4. OBTENER LIBROS POR AUTOR
    // ==========================================
    public List<Libro> obtenerLibrosPorAutor(String autorBuscado) {
        String sql = "SELECT id, titulo, autor, isbn, estanteria_id, editorial, anio_publicacion, copias_disponibles FROM tlibros WHERE autor LIKE ?";
        List<Libro> libros = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + autorBuscado + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapearLibro(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }

    // ==========================================
    // 5. LISTAR SOCIOS CON PRÉSTAMOS (Retorna lista de Préstamos enriquecidos)
    // ==========================================
    public List<Prestamo> listarSociosConPrestamos(boolean ordenarPorTituloLibro) {
        String sql = "SELECT p.id, p.libro_id, p.socio_id, p.fecha_prestamo, p.fecha_devolucion_limite, p.fecha_devolucion_real, p.devuelto " +
                "FROM tprestamos p " +
                "JOIN tlibros l ON p.libro_id = l.id";
        if (ordenarPorTituloLibro) {
            sql += " ORDER BY l.titulo ASC";
        }

        List<Prestamo> prestamos = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                prestamos.add(mapearPrestamo(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return prestamos;
    }

    // ==========================================
    // 6. SOCIOS CON LIBRO ESPECÍFICO (por Título o ISBN)
    // ==========================================
    public List<Socio> sociosConLibroEspecifico(String criterio) {
        String sql = "SELECT DISTINCT s.id, s.nombre, s.email, s.telefono FROM tsocios s " +
                "JOIN tprestamos p ON s.id = p.socio_id " +
                "JOIN tlibros l ON p.libro_id = l.id " +
                "WHERE l.titulo LIKE ? OR l.isbn = ?";
        List<Socio> socios = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + criterio + "%");
            pstmt.setString(2, criterio);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    socios.add(mapearSocio(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return socios;
    }

    // ==========================================
    // 7. ACTUALIZAR DATOS DE UN LIBRO
    // ==========================================
    public boolean actualizarLibro(int id, String editorial, int anio, int copias) {
        String sql = "UPDATE tlibros SET editorial = ?, anio_publicacion = ?, copias_disponibles = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, editorial);
            pstmt.setInt(2, anio);
            pstmt.setInt(3, copias);
            pstmt.setInt(4, id);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================================
    // 8. HISTORIAL DE PRÉSTAMOS DE UN USUARIO
    // ==========================================
    public List<Prestamo> historialPrestamosUsuario(int socioId) {
        String sql = "SELECT id, libro_id, socio_id, fecha_prestamo, fecha_devolucion_limite, fecha_devolucion_real, devuelto " +
                "FROM tprestamos WHERE socio_id = ?";
        List<Prestamo> historial = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, socioId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    historial.add(mapearPrestamo(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return historial;
    }

    // ==========================================
    // 9. CONTAR LIBROS PRESTADOS
    // ==========================================
    public int contarLibrosPrestados() {
        String sql = "SELECT COUNT(*) AS total FROM tprestamos WHERE devuelto = FALSE";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ==========================================
    // 10. BUSCAR LIBRO POR ISBN
    // ==========================================
    public Libro buscarLibroPorIsbn(String isbn) {
        String sql = "SELECT id, titulo, autor, isbn, estanteria_id, editorial, anio_publicacion, copias_disponibles FROM tlibros WHERE isbn = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, isbn);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearLibro(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ==========================================
    // 11. PRÉSTAMOS VENCIDOS
    // ==========================================
    public List<Prestamo> listarPrestamosVencidos() {
        String sql = "SELECT id, libro_id, socio_id, fecha_prestamo, fecha_devolucion_limite, fecha_devolucion_real, devuelto " +
                "FROM tprestamos WHERE devuelto = FALSE AND fecha_devolucion_limite < ?";
        List<Prestamo> vencidos = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, Date.valueOf(LocalDate.now()));
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    vencidos.add(mapearPrestamo(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vencidos;
    }

    // ==========================================
    // 12. LIBROS MÁS POPULARES
    // ==========================================
    public List<Libro> librosMasPopulares() {
        String sql = "SELECT l.id, l.titulo, l.autor, l.isbn, l.estanteria_id, l.editorial, l.anio_publicacion, l.copias_disponibles, COUNT(p.id) AS total_prestamos " +
                "FROM tlibros l JOIN tprestamos p ON l.id = p.libro_id " +
                "GROUP BY l.id, l.titulo, l.autor, l.isbn, l.estanteria_id, l.editorial, l.anio_publicacion, l.copias_disponibles " +
                "ORDER BY total_prestamos DESC";
        List<Libro> populares = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                populares.add(mapearLibro(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return populares;
    }

    // ==========================================
    // MÉTODOS AUXILIARES DE MAPEO
    // ==========================================
    private Libro mapearLibro(ResultSet rs) throws SQLException {
        Libro libro = new Libro();
        libro.setId(rs.getInt("id"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setAutor(rs.getString("autor"));
        libro.setIsbn(rs.getString("isbn"));
        libro.setEstanteriaId(rs.getInt("estanteria_id"));
        libro.setEditorial(rs.getString("editorial"));
        libro.setAnioPublicacion(rs.getInt("anio_publicacion"));
        libro.setCopiasDisponibles(rs.getInt("copias_disponibles"));
        return libro;
    }

    private Socio mapearSocio(ResultSet rs) throws SQLException {
        Socio socio = new Socio();
        socio.setId(rs.getInt("id"));
        socio.setNombre(rs.getString("nombre"));
        socio.setEmail(rs.getString("email"));
        socio.setTelefono(rs.getString("telefono"));
        return socio;
    }

    private Prestamo mapearPrestamo(ResultSet rs) throws SQLException {
        Prestamo prestamo = new Prestamo();
        prestamo.setId(rs.getInt("id"));
        prestamo.setLibroId(rs.getInt("libro_id"));
        prestamo.setSocioId(rs.getInt("socio_id"));

        Date fechaP = rs.getDate("fecha_prestamo");
        if (fechaP != null) prestamo.setFechaPrestamo(fechaP.toLocalDate());

        Date fechaL = rs.getDate("fecha_devolucion_limite");
        if (fechaL != null) prestamo.setFechaDevolucionLimite(fechaL.toLocalDate());

        Date fechaR = rs.getDate("fecha_devolucion_real");
        if (fechaR != null) prestamo.setFechaDevolucionReal(fechaR.toLocalDate());

        prestamo.setDevuelto(rs.getBoolean("devuelto"));
        return prestamo;
    }
}