package dao;

import modelo.Asistente;
import modelo.Evento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {
    private String url = "jdbc:mysql://localhost:3307/Eventos";
    private String user = "root";
    private String password = "1234";


    public void insertarEvento(Evento e) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "INSERT INTO eventos(nombre, ubicacion, fecha, precio) VALUES(?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getUbicacion());
            ps.setDate(3, e.getFecha());
            ps.setDouble(4, e.getPrecio());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    public void actualizarEvento(int id, Evento nuevo) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "UPDATE eventos SET nombre=?, ubicacion=?, fecha=?, precio=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nuevo.getNombre());
            ps.setString(2, nuevo.getUbicacion());
            ps.setDate(3, nuevo.getFecha());
            ps.setDouble(4, nuevo.getPrecio());
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    public void borrarEvento(int id) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "DELETE FROM eventos WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    public List<Object[]> eventosConTotalAsistentes() {
        List<Object[]> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT e.nombre, COUNT(i.asistente_id) AS total " +
                            "FROM eventos e " +
                            "LEFT JOIN inscripciones i ON e.id = i.evento_id " +
                            "GROUP BY e.id, e.nombre";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] fila = new Object[2];
                fila[0] = rs.getString("nombre");
                fila[1] = rs.getInt("total");
                lista.add(fila);
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return lista;
    }


    public List<Asistente> asistentesDeEvento(int id) {
        List<Asistente> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT a.* FROM asistentes a " +
                            "JOIN inscripciones i ON a.id = i.asistente_id " +
                            "WHERE i.evento_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Asistente a = new Asistente();
                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setEmail(rs.getString("email"));
                a.setEdad(rs.getInt("edad"));
                lista.add(a);
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return lista;
    }


    public List<Evento> eventosMas2Asistentes() {
        List<Evento> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT e.* FROM eventos e " +
                            "JOIN inscripciones i ON e.id = i.evento_id " +
                            "GROUP BY e.id " +
                            "HAVING COUNT(i.asistente_id) > 2";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Evento e = new Evento();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setUbicacion(rs.getString("ubicacion"));
                e.setFecha(rs.getDate("fecha"));
                e.setPrecio(rs.getDouble("precio"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return lista;
    }


    public List<String> top3EventosMasIngresos() {
        List<String> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT e.nombre, (COUNT(i.asistente_id) * e.precio) AS ingresos " +
                            "FROM eventos e " +
                            "JOIN inscripciones i ON e.id = i.evento_id " +
                            "GROUP BY e.id, e.nombre, e.precio " +
                            "ORDER BY ingresos DESC " +
                            "LIMIT 3";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("nombre") + " -> " + rs.getDouble("ingresos"));
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return lista;
    }


    public Evento eventoMasCaroUbicacion(String ubicacion) {
        Evento e = null;
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql =
                    "SELECT * FROM eventos WHERE ubicacion=? ORDER BY precio DESC LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, ubicacion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                e = new Evento();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setUbicacion(rs.getString("ubicacion"));
                e.setFecha(rs.getDate("fecha"));
                e.setPrecio(rs.getDouble("precio"));
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return e;
    }
}