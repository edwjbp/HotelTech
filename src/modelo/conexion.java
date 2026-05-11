package modelo;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {

    private final String base = "HotelDB";
    private final String user = "root"; 
    private final String password = ""; 
    private final String url = "jdbc:mysql://localhost:3306/" + base + "?useSSL=false&serverTimezone=UTC";
    private Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado a MySQL correctamente");
        } catch (Exception e) {
            System.out.println("Error en conexión: " + e.getMessage());
        }
        return con;
    }
}