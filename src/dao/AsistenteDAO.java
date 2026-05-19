package dao;

import modelo.Asistente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsistenteDAO {
    // Datos de conexión unificados para tu entrega
    private String url = "jdbc:mysql://localhost:3306/gestion_eventos";
    private String user = "root";
    private String password = "root";

    // INSERCIÓN DE UN ASISTENTE:
    public void insertarAsistente(Asistente a) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "INSERT INTO asistentes (nombre, email, edad) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getEmail());
            ps.setInt(3, a.getEdad());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ACTUALIZACIÓN DE CUALQUIER CAMPO DE UN ASISTENTE SALVO SU ID:
    public void actualizarAsistente(int id, Asistente a) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "UPDATE asistentes SET nombre=?, email=?, edad=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getEmail());
            ps.setInt(3, a.getEdad());
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // BORRADO DE UN ASISTENTE SEGÚN ID:
    public void borrarAsistente(int id) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "DELETE FROM asistentes WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // INSCRIBIR A UN ASISTENTE A UN EVENTO SEGÚN SUS IDS EN UNA FECHA DADA POR PARÁMETRO:
    public void inscribirAsistente(int idAsistente, int idEvento, String fecha) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "INSERT INTO inscripciones (asistente_id, evento_id, fecha_inscripcion) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idAsistente);
            ps.setInt(2, idEvento);
            ps.setString(3, fecha);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ELIMINAR LA INSCRIPCIÓN DE UN ASISTENTE DE UN EVENTO SEGÚN SUS IDS:
    public void eliminarInscripcion(int idAsistente, int idEvento) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "DELETE FROM inscripciones WHERE asistente_id=? AND evento_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idAsistente);
            ps.setInt(2, idEvento);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // OBTENER LOS ASISTENTES CON GASTO TOTAL:
    public List<String> asistentesConGastoTotal() {
        List<String> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT a.nombre, SUM(e.precio) AS total " +
                            "FROM asistentes a " +
                            "JOIN inscripciones i ON a.id = i.asistente_id " +
                            "JOIN eventos e ON e.id = i.evento_id " +
                            "GROUP BY a.id, a.nombre";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("nombre") + " -> " + rs.getDouble("total") + "€");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return lista;
    }

    // OBTENER LA MEDIA DE EDAD DE LOS ASISTENTES:
    public double mediaEdadAsistentes() {
        double media = 0;
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "SELECT AVG(edad) FROM asistentes";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                media = rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return media;
    }

    // OBTENER LOS ASISTENTES QUE NO SE HAN INSCRITO EN NINGÚN EVENTO:
    public List<Asistente> asistentesSinEventos() {
        List<Asistente> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT * FROM asistentes a " +
                            "WHERE NOT EXISTS (SELECT * FROM inscripciones i WHERE i.asistente_id = a.id)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Asistente a = new Asistente(
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getInt("edad")
                );
                a.setId(rs.getInt("id"));
                lista.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return lista;
    }
}