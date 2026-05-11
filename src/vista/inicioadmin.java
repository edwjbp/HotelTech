package vista;

public class inicioadmin extends javax.swing.JFrame {

    public inicioadmin() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnGestionHoteles = new javax.swing.JButton();
        btnGestionTipos = new javax.swing.JButton();
        btnGestionHabitaciones = new javax.swing.JButton();
        btnGestionUsuarios = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("MENÚ ADMINISTRADOR");

        btnGestionHoteles.setText("Gestionar Hoteles");
        btnGestionHoteles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionHotelesActionPerformed(evt);
            }
        });

        btnGestionTipos.setText("Gestionar tipos de habitacion");
        btnGestionTipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionTiposActionPerformed(evt);
            }
        });

        btnGestionHabitaciones.setText("Gestionar Habitaciones");
        btnGestionHabitaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionHabitacionesActionPerformed(evt);
            }
        });

        btnGestionUsuarios.setText("Gestionar usuarios");
        btnGestionUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionUsuariosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(254, 254, 254)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(btnGestionHoteles)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnGestionUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnGestionTipos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(btnGestionHabitaciones)))
                .addContainerGap(89, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jLabel1)
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGestionHoteles)
                    .addComponent(btnGestionTipos)
                    .addComponent(btnGestionHabitaciones))
                .addGap(18, 18, 18)
                .addComponent(btnGestionUsuarios)
                .addContainerGap(186, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGestionHotelesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionHotelesActionPerformed
        frmHotel vista = new frmHotel();
        vista.setLocationRelativeTo(this);
        vista.setVisible(true);
    }//GEN-LAST:event_btnGestionHotelesActionPerformed

    private void btnGestionTiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionTiposActionPerformed
        frmTipoHabitacion vista = new frmTipoHabitacion();
        vista.setLocationRelativeTo(this);
        vista.setVisible(true);
    }//GEN-LAST:event_btnGestionTiposActionPerformed

    private void btnGestionHabitacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionHabitacionesActionPerformed
        frmHabitacion vista = new frmHabitacion();
        vista.setLocationRelativeTo(this);
        vista.setVisible(true);
    }//GEN-LAST:event_btnGestionHabitacionesActionPerformed

    private void btnGestionUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionUsuariosActionPerformed
    vista.gestionUsuarios vistaUsuarios = new vista.gestionUsuarios();
    modelo.usuario modeloUsuario = new modelo.usuario();
    modelo.consultasusuario consultas = new modelo.consultasusuario();
    
    controlador.CtrlAdminUsuarios ctrl = new controlador.CtrlAdminUsuarios(vistaUsuarios, modeloUsuario, consultas);
    
    vistaUsuarios.setLocationRelativeTo(this);
    vistaUsuarios.setVisible(true);    }//GEN-LAST:event_btnGestionUsuariosActionPerformed

 
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new inicioadmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnGestionHabitaciones;
    public javax.swing.JButton btnGestionHoteles;
    public javax.swing.JButton btnGestionTipos;
    public javax.swing.JButton btnGestionUsuarios;
    public javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
