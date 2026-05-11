package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JOptionPane;

import modelo.usuario;
import modelo.consultasusuario;
import vista.gestionUsuarios;

public class CtrlAdminUsuarios implements ActionListener {

    private gestionUsuarios view;
    private usuario model;
    private consultasusuario consultas;

    public CtrlAdminUsuarios(gestionUsuarios view, usuario model, consultasusuario consultas) {
        this.view = view;
        this.model = model;
        this.consultas = consultas;

        // Botones
        this.view.btnCargarUsuarios.addActionListener(this);
        this.view.btnGuardarRol.addActionListener(this);
        this.view.btnCerrar.addActionListener(this);

        // Clic tabla
        this.view.tblUsuarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarSeleccionTabla();
            }
        });

        cargarTabla();
    }


    private void cargarTabla() {
        consultas.listarUsuarios(view.tblUsuarios);
    }


    private void limpiarCampos() {
        view.txtIdUsuario.setText("");
        view.txtNombreUsuario.setText("");
        view.txtUsuario.setText("");
        view.txtCorreo.setText("");
        view.cbRol.setSelectedIndex(-1);
    }


    private void cargarSeleccionTabla() {

        int fila = view.tblUsuarios.getSelectedRow();

        if (fila >= 0) {

            view.txtIdUsuario.setText(view.tblUsuarios.getValueAt(fila, 0).toString());
            view.txtNombreUsuario.setText(view.tblUsuarios.getValueAt(fila, 1).toString());
            view.txtUsuario.setText(view.tblUsuarios.getValueAt(fila, 2).toString());
            view.txtCorreo.setText(view.tblUsuarios.getValueAt(fila, 3).toString());

            String rol = view.tblUsuarios.getValueAt(fila, 4).toString();
            view.cbRol.setSelectedItem(rol);
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == view.btnCargarUsuarios) {
            cargarTabla();
        }

        // Guardar rol
        if (e.getSource() == view.btnGuardarRol) {

            if (view.txtIdUsuario.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "Debe seleccionar un usuario.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (view.cbRol.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(view,
                        "Debe seleccionar un rol.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int id = Integer.parseInt(view.txtIdUsuario.getText());
                String nuevoRol = view.cbRol.getSelectedItem().toString();

                if (!nuevoRol.equals("cliente") &&
                    !nuevoRol.equals("empleado") &&
                    !nuevoRol.equals("admin")) {

                    JOptionPane.showMessageDialog(view,
                            "Rol inválido.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (consultas.actualizarRol(id, nuevoRol)) {

                    JOptionPane.showMessageDialog(view,
                            "Rol actualizado correctamente.",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);

                    cargarTabla();
                    limpiarCampos();

                } else {
                    JOptionPane.showMessageDialog(view,
                            "No se pudo actualizar el rol.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view,
                        "ID no válido.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        // Cerrar
        if (e.getSource() == view.btnCerrar) {
            view.dispose();
        }
    }
}
