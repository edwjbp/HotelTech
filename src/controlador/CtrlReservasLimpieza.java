package controlador;

import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import modelo.ConsultasReserva;
import vista.frmReservasLimpieza;

public class CtrlReservasLimpieza {
    
    private frmReservasLimpieza vista;
    private ConsultasReserva consultas;
    
    public CtrlReservasLimpieza(frmReservasLimpieza vista, ConsultasReserva consultas) {
        this.vista = vista;
        this.consultas = consultas;
    }
    
    public void iniciar() {
        vista.setTitle("Reservas para limpieza");
        vista.setLocationRelativeTo(null);
        cargarTabla();
    }
    
    private void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Reserva");
        modelo.addColumn("Habitación");
        modelo.addColumn("Hotel");
        modelo.addColumn("Fecha entrada");
        modelo.addColumn("Fecha salida");
        
        try {
            ResultSet rs = consultas.listarParaLimpieza();
            while (rs != null && rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_reserva");
                fila[1] = rs.getString("habitacion");
                fila[2] = rs.getString("hotel");
                fila[3] = rs.getString("fecha_entrada");
                fila[4] = rs.getString("fecha_salida");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error llenando tabla de limpieza: " + e.getMessage());
        }
        
        vista.tblReservasLimpieza.setModel(modelo);
    }
}
