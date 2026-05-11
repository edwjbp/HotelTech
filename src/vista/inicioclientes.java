package vista;

import modelo.Reserva;
import modelo.ConsultasReserva;
import modelo.ConsultasHabitacion;
import modelo.ConsultasHotel;


import vista.frmBusquedaHabitaciones;
import vista.frmReserva;


import controlador.CtrlBusquedaHabitaciones;
import controlador.CtrlReserva;

public class inicioclientes extends javax.swing.JFrame {


    public inicioclientes() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnBuscarCliente = new javax.swing.JButton();
        btnReservarCliente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("MENÚ DE CLIENTES");

        btnBuscarCliente.setText("Buscar Habitaciones");
        btnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarClienteActionPerformed(evt);
            }
        });

        btnReservarCliente.setText("Reservar");
        btnReservarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReservarClienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(jLabel1))
                            .addComponent(btnBuscarCliente)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addComponent(btnReservarCliente)))
                .addContainerGap(105, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addGap(47, 47, 47)
                .addComponent(btnBuscarCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnReservarCliente)
                .addContainerGap(70, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
        frmBusquedaHabitaciones vista = new frmBusquedaHabitaciones();
        ConsultasHabitacion cHab = new ConsultasHabitacion();
        ConsultasHotel cHot = new ConsultasHotel();
        CtrlBusquedaHabitaciones ctrl = new CtrlBusquedaHabitaciones(vista, cHab, cHot);
        ctrl.iniciar();
        vista.setLocationRelativeTo(this);
        vista.setVisible(true);
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnReservarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservarClienteActionPerformed
        Reserva modelo = new Reserva();
        ConsultasReserva consultas = new ConsultasReserva();
        frmReserva vista = new frmReserva();
        CtrlReserva ctrl = new CtrlReserva(modelo, consultas, vista);
        ctrl.iniciar();
        vista.setLocationRelativeTo(this);
        vista.setVisible(true);
    }//GEN-LAST:event_btnReservarClienteActionPerformed

    public static void main(String args[]) {


        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new inicioclientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnBuscarCliente;
    public javax.swing.JButton btnReservarCliente;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
