package controlador;   

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import modelo.ConsultasHabitacion;
import modelo.ConsultasHotel;
import vista.frmBusquedaHabitaciones;

public class CtrlBusquedaHabitaciones implements ActionListener {
    
    private frmBusquedaHabitaciones vista;
    private ConsultasHabitacion consultasHab;
    private ConsultasHotel consultasHotel;
    
    public CtrlBusquedaHabitaciones(frmBusquedaHabitaciones vista,
                                    ConsultasHabitacion consultasHab,
                                    ConsultasHotel consultasHotel) {
        this.vista = vista;
        this.consultasHab = consultasHab;
        this.consultasHotel = consultasHotel;
        
        this.vista.btnBuscarHabitaciones.addActionListener(this);
    }
    
    public void iniciar() {
        vista.setTitle("Búsqueda de habitaciones");
        vista.setLocationRelativeTo(null);
        cargarHotelesEnCombo();
    }
    
    private void cargarHotelesEnCombo() {
        try {
            ResultSet rs = consultasHotel.listar();
            vista.cmbHotelBusqueda.removeAllItems();
            while (rs != null && rs.next()) {
                String item = rs.getInt("id_hotel") + " - " + rs.getString("nombre");
                vista.cmbHotelBusqueda.addItem(item);
            }
        } catch (Exception e) {
            System.out.println("Error cargando hoteles: " + e.getMessage());
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnBuscarHabitaciones) {
            try {
                String seleccionado = (String) vista.cmbHotelBusqueda.getSelectedItem();
                if (seleccionado == null) {
                    JOptionPane.showMessageDialog(vista, "Seleccione un hotel.");
                    return;
                }
                String[] partes = seleccionado.split(" - ");
                int idHotel = Integer.parseInt(partes[0]);
                
                int capacidad = Integer.parseInt(vista.txtCapacidadMinima.getText());
                boolean mascotas = vista.chkMascotasBusqueda.isSelected();
                boolean movReducida = vista.chkMovReducidaBusqueda.isSelected();
                
                ResultSet rs = consultasHab.buscar(idHotel, capacidad, mascotas, movReducida);
                
                DefaultTableModel modelo = new DefaultTableModel();
                modelo.addColumn("ID");
                modelo.addColumn("Número");
                modelo.addColumn("Tipo");
                modelo.addColumn("Capacidad");
                modelo.addColumn("Hotel");
                
                while (rs != null && rs.next()) {
                    Object[] fila = new Object[5];
                    fila[0] = rs.getInt("id_habitacion");
                    fila[1] = rs.getString("numero");
                    fila[2] = rs.getString("tipo");
                    fila[3] = rs.getInt("capacidad");
                    fila[4] = rs.getString("hotel");
                    modelo.addRow(fila);
                }
                
                vista.tblHabitaciones.setModel(modelo);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Capacidad mínima inválida.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vista, "Error en la búsqueda.");
            }
        }
    }
}

