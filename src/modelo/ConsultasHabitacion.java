package modelo;


import java.sql.*;

public class ConsultasHabitacion extends conexion {

    public boolean registrar(Habitacion h) {
        String sql = "INSERT INTO habitacion(id_hotel, id_tipo, numero, permite_mascotas) VALUES (?, ?, ?, ?)";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, h.getIdHotel());
            ps.setInt(2, h.getIdTipo());
            ps.setString(3, h.getNumero());
            ps.setBoolean(4, h.isPermiteMascotas());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrando habitación: " + e.getMessage());
            return false;
        }
    }

    // Búsqueda por criterios
    public ResultSet buscar(int idHotel, int capacidadMin, boolean mascotas, boolean movilidadReducida) {
        String sql = """
        SELECT h.id_habitacion, h.numero, t.nombre AS tipo, t.capacidad, ho.nombre AS hotel
        FROM habitacion h
        INNER JOIN tipo_habitacion t ON h.id_tipo = t.id_tipo
        INNER JOIN hotel ho ON ho.id_hotel = h.id_hotel
        WHERE ho.id_hotel = ?
          AND t.capacidad >= ?
          AND h.permite_mascotas = ?
          AND t.movilidad_reducida = ?;
        """;

        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idHotel);
            ps.setInt(2, capacidadMin);
            ps.setBoolean(3, mascotas);
            ps.setBoolean(4, movilidadReducida);

            return ps.executeQuery();

        } catch (SQLException e) {
            System.out.println("Error de búsqueda: " + e.getMessage());
            return null;
        }
    }
}
