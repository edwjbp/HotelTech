package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class consultasusuario extends conexion {


    public boolean login(usuario u) {
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();

        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contrasenia = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getContrasenia());
            rs = ps.executeQuery();

            if (rs.next()) {
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setPuesto(rs.getString("puesto"));
                u.setReservasRealizadas(rs.getInt("reservasrealizadas"));
                return true;
            }

        } catch (Exception e) {
            System.out.println("Error login: " + e);
        }
        return false;
    }

    public boolean usuarioExiste(String usuario, String correo) {
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();

        String sql = "SELECT * FROM usuarios WHERE usuario = ? OR correo = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, correo);
            rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            System.out.println("Error validando usuario/correo: " + e);
        }

        return true;
    }


    public boolean registrar(usuario u) {
        PreparedStatement ps;
        Connection con = getConexion();

        String sql = "INSERT INTO usuarios(nombre, usuario, correo, contrasenia, puesto, reservasrealizadas) VALUES(?,?,?,?,?,0)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getContrasenia());
            ps.setString(5, "cliente");

            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error registrando usuario: " + e);
        }
        return false;
    }

    public void listarUsuarios(JTable tabla) {

        Connection con = getConexion();

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Usuario");
        modelo.addColumn("Correo");
        modelo.addColumn("Rol");

        String sql = "SELECT id, nombre, usuario, correo, puesto FROM usuarios";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("usuario"),
                    rs.getString("correo"),
                    rs.getString("puesto")
                });
            }

            tabla.setModel(modelo);

        } catch (Exception e) {
            System.out.println("Error al listar usuarios: " + e);
        }
    }

    public boolean actualizarRol(int idUsuario, String nuevoRol) {

        String sql = "UPDATE usuarios SET puesto = ? WHERE id = ?";
        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nuevoRol);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar rol: " + e.getMessage());
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.out.println("Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
}
