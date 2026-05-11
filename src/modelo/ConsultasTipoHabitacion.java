package modelo;


import java.sql.*;

public class ConsultasTipoHabitacion extends conexion {

    public boolean registrar(TipoHabitacion t) {
        String sql = "INSERT INTO tipo_habitacion(nombre, capacidad, movilidad_reducida) VALUES (?, ?, ?)";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNombre());
            ps.setInt(2, t.getCapacidad());
            ps.setBoolean(3, t.isMovilidadReducida());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrando tipo: " + e.getMessage());
            return false;
        }
    }

    public ResultSet listar() {
        String sql = "SELECT * FROM tipo_habitacion";

        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();

        } catch (SQLException e) {
            System.out.println("Error cargando tipos: " + e.getMessage());
            return null;
        }
    }
}
