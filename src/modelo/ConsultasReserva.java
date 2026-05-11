package modelo;

import java.sql.*;

public class ConsultasReserva extends conexion {

    public boolean registrar(Reserva r) {
        String sql = "INSERT INTO reserva(id_usuario, id_habitacion, fecha_entrada, fecha_salida) VALUES (?, ?, ?, ?)";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getIdUsuario());
            ps.setInt(2, r.getIdHabitacion());
            ps.setString(3, r.getFechaEntrada());
            ps.setString(4, r.getFechaSalida());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error guardando reserva: " + e.getMessage());
            return false;
        }
    }

    public boolean modificar(Reserva r) {
        String sql = "UPDATE reserva SET id_habitacion=?, fecha_entrada=?, fecha_salida=? WHERE id_reserva=?";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getIdHabitacion());
            ps.setString(2, r.getFechaEntrada());
            ps.setString(3, r.getFechaSalida());
            ps.setInt(4, r.getIdReserva());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error modificando reserva: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(Reserva r) {
        String sql = "DELETE FROM reserva WHERE id_reserva=?";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getIdReserva());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminando reserva: " + e.getMessage());
            return false;
        }
    }
    
    public int contarReservasCliente(int idUsuario) {
    String sql = "SELECT COUNT(*) AS total FROM reserva WHERE id_usuario = ?";
    int total = 0;

    try (Connection con = getConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            total = rs.getInt("total");
        }

    } catch (SQLException e) {
        System.out.println("Error contando reservas: " + e.getMessage());
    }

    return total;
}
    public boolean hayConflictoHorario(int idHabitacion, String nuevaEntrada, String nuevaSalida) {
    String sql = "SELECT COUNT(*) AS total FROM reserva " +
                 "WHERE id_habitacion = ? " +
                 "AND NOT ( " +
                 "    ? >= DATE_ADD(fecha_salida, INTERVAL 3 HOUR) " +
                 "    OR " +
                 "    ? <= DATE_SUB(fecha_entrada, INTERVAL 3 HOUR) " +
                 ")";

    int total = 0;

    try (Connection con = getConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idHabitacion);
        ps.setString(2, nuevaEntrada);
        ps.setString(3, nuevaSalida);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            total = rs.getInt("total");
        }

    } catch (SQLException e) {
        System.out.println("Error verificando conflicto de horario: " + e.getMessage());
    }

    // Si total > 0, hay choque de horario
    return total > 0;
}
    public ResultSet listarParaLimpieza() {
    String sql = "SELECT r.id_reserva, h.numero AS habitacion, ho.nombre AS hotel, " +
                 "r.fecha_entrada, r.fecha_salida " +
                 "FROM reserva r " +
                 "INNER JOIN habitacion h ON r.id_habitacion = h.id_habitacion " +
                 "INNER JOIN hotel ho ON h.id_hotel = ho.id_hotel " +
                 "ORDER BY r.fecha_entrada ASC";

    try {
        Connection con = getConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        return ps.executeQuery();
    } catch (SQLException e) {
        System.out.println("Error listando reservas para limpieza: " + e.getMessage());
        return null;
    }
}
}

