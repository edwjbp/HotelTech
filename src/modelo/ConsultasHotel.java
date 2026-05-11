package modelo;

import java.sql.*;

public class ConsultasHotel extends conexion {

    public boolean registrar(Hotel h) {
        String sql = "INSERT INTO hotel(nombre, ciudad, direccion) VALUES (?, ?, ?)";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, h.getNombre());
            ps.setString(2, h.getCiudad());
            ps.setString(3, h.getDireccion());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrando hotel: " + e.getMessage());
            return false;
        }
    }

    public ResultSet listar() {
        String sql = "SELECT * FROM hotel";

        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();

        } catch (SQLException e) {
            System.out.println("Error listando hoteles: " + e.getMessage());
            return null;
        }
    }
}

