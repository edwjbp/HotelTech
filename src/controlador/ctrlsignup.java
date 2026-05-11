package controlador;

import modelo.usuario;
import modelo.consultasusuario;
import vista.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ctrlsignup implements ActionListener {

    private login view;
    private usuario model;
    private consultasusuario consultas;

    public ctrlsignup(login view, usuario model, consultasusuario consultas) {
        this.view = view;
        this.model = model;
        this.consultas = consultas;

        this.view.issignin.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == view.issignin) {

            String usuario = view.userlogin.getText().trim();
            String correo  = view.emaillogin.getText().trim();
            String pass    = view.passlogin.getText().trim();
            String nombre  = view.namelogin.getText().trim();

            if (usuario.isEmpty() || correo.isEmpty() || pass.isEmpty() || nombre.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "Debe completar usuario, nombre, correo y contraseña.",
                        "Datos incompletos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (consultas.usuarioExiste(usuario, correo)) {
                JOptionPane.showMessageDialog(view,
                        "El usuario o correo ya está en uso.",
                        "Error al crear cuenta",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.setUsuario(usuario);
            model.setCorreo(correo);
            model.setContrasenia(pass);
            model.setNombre(nombre);
            model.setPuesto("cliente");
            model.setReservasRealizadas(0);

            if (consultas.registrar(model)) {

                JOptionPane.showMessageDialog(view,
                        "Cuenta creada exitosamente.\nBienvenido " + model.getNombre(),
                        "Registro exitoso",
                        JOptionPane.INFORMATION_MESSAGE);

                inicioclientes cli = new inicioclientes();
                cli.setLocationRelativeTo(null);
                cli.setVisible(true);
                view.dispose();

            } else {
                JOptionPane.showMessageDialog(view,
                        "Error al registrar usuario.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
