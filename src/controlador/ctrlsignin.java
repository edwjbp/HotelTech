package controlador;

import modelo.usuario;
import modelo.consultasusuario;
import vista.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ctrlsignin implements ActionListener {

    private signin view;
    private usuario model;
    private consultasusuario consultas;

    public ctrlsignin(signin view, usuario model, consultasusuario consultas) {
        this.view = view;
        this.model = model;
        this.consultas = consultas;

        this.view.issignin.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.issignin) {

            String usuario = view.usersignin.getText().trim();
            String pass    = view.passsignin.getText().trim();

            if (usuario.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "Debe ingresar usuario y contraseña.",
                        "Datos incompletos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            model.setUsuario(usuario);
            model.setContrasenia(pass);

            if (consultas.login(model)) {
                switch (model.getPuesto()) {
                    case "admin":
                        inicioadmin admin = new inicioadmin();
                        admin.setLocationRelativeTo(null);
                        admin.setVisible(true);
                        view.dispose();
                        break;

                    case "empleado":
                        inicioempleado emp = new inicioempleado();
                        emp.setLocationRelativeTo(null);
                        emp.setVisible(true);
                        view.dispose();
                        break;

                    default:
                        inicioclientes cli = new inicioclientes();
                        cli.setLocationRelativeTo(null);
                        cli.setVisible(true);
                        view.dispose();
                        break;
                }

            } else {
                JOptionPane.showMessageDialog(view,
                        "Usuario o contraseña incorrectos.",
                        "Acceso denegado",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
