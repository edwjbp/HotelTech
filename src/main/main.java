package main;

import vista.signin;
import modelo.usuario;
import modelo.consultasusuario;
import controlador.ctrlsignin;

public class main {

    public static void main(String[] args) {

        signin vSignin = new signin();

        usuario mUsuario = new usuario();
        consultasusuario mConsultas = new consultasusuario();

        ctrlsignin cSignin = new ctrlsignin(vSignin, mUsuario, mConsultas);

        vSignin.setLocationRelativeTo(null);
        vSignin.setVisible(true);
    }
}
