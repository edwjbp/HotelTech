package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import modelo.Reserva;
import modelo.ConsultasReserva;
import vista.frmReserva;

public class CtrlReserva implements ActionListener {
    
    private Reserva modelo;
    private ConsultasReserva consultas;
    private frmReserva vista;
    
    public CtrlReserva(Reserva modelo, ConsultasReserva consultas, frmReserva vista) {
        this.modelo = modelo;
        this.consultas = consultas;
        this.vista = vista;
        
        this.vista.btnGuardarReserva.addActionListener(this);
        this.vista.btnModificarReserva.addActionListener(this);
        this.vista.btnEliminarReserva.addActionListener(this);
    }
    
    public void iniciar() {
        vista.setTitle("Gestión de reservas");
        vista.setLocationRelativeTo(null);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == vista.btnGuardarReserva) {
            try {
                modelo.setIdUsuario(Integer.parseInt(vista.txtIdUsuario.getText()));
                modelo.setIdHabitacion(Integer.parseInt(vista.txtIdHabitacion.getText()));
                modelo.setFechaEntrada(vista.txtFechaEntrada.getText());
                modelo.setFechaSalida(vista.txtFechaSalida.getText());
                
                if (consultas.registrar(modelo)) {
                    JOptionPane.showMessageDialog(vista, "Reserva registrada.");
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(vista, "Error al registrar.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Datos numéricos inválidos.");
            }
        }
        
        if (e.getSource() == vista.btnModificarReserva) {
            try {
                modelo.setIdReserva(Integer.parseInt(vista.txtIdReserva.getText()));
                modelo.setIdHabitacion(Integer.parseInt(vista.txtIdHabitacion.getText()));
                modelo.setFechaEntrada(vista.txtFechaEntrada.getText());
                modelo.setFechaSalida(vista.txtFechaSalida.getText());
                
                if (consultas.modificar(modelo)) {
                    JOptionPane.showMessageDialog(vista, "Reserva modificada.");
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(vista, "Error al modificar.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Datos numéricos inválidos.");
            }
        }
        
        if (e.getSource() == vista.btnEliminarReserva) {
            try {
                modelo.setIdReserva(Integer.parseInt(vista.txtIdReserva.getText()));
                if (consultas.eliminar(modelo)) {
                    JOptionPane.showMessageDialog(vista, "Reserva eliminada.");
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(vista, "Error al eliminar.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "ID inválido.");
            }
        }
    }
    
    private void limpiar() {
        vista.txtIdReserva.setText("");
        vista.txtIdUsuario.setText("");
        vista.txtIdHabitacion.setText("");
        vista.txtFechaEntrada.setText("");
        vista.txtFechaSalida.setText("");
    }
}

