import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.ServicioAutenticacion;
import modelo.Usuario;

public class FrmAdmin extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmAdmin.class.getName());
    private final ServicioAutenticacion servicio;

    public FrmAdmin() {
        this(new ServicioAutenticacion());
    }

    public FrmAdmin(ServicioAutenticacion servicio) {
        initComponents();
        this.servicio = servicio;
        this.setLocationRelativeTo(null);
        this.setTitle("Panel de Administrador");
        cargarDatosSesion();
        cargarTablaUsuarios();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBienvenida = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        btnDesbloquear = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBienvenida.setText("jLabel1");

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblUsuarios);

        btnDesbloquear.setText("Desbloquear Usuario");
        btnDesbloquear.addActionListener(this::btnDesbloquearActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(lblBienvenida))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(btnDesbloquear)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion)
                .addGap(65, 65, 65))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(lblBienvenida)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDesbloquear)
                    .addComponent(btnCerrarSesion))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void cargarDatosSesion() {
        Usuario activo = servicio.getUsuarioActivo();
        if (activo != null) {
            lblBienvenida.setText("Administrador: " + activo.getNombreCompleto() + " (" + activo.getUsername() + ")");
        }
    }

    private void cargarTablaUsuarios() {
        String[] columnas = {"Usuario", "Nombre", "Rol", "Intentos", "Estado"};
        DefaultTableModel modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Usuario u : servicio.obtenerTodosLosUsuarios()) {
            Object[] fila = {
                u.getUsername(),
                u.getNombreCompleto(),
                u.getRol().name(),
                u.getIntentosFallidos() + " / " + Usuario.MAX_INTENTOS,
                u.isBloqueado() ? "BLOQUEADO" : "ACTIVO"
            };
            modeloTabla.addRow(fila);
        }
        tblUsuarios.setModel(modeloTabla);
    }
    private void btnDesbloquearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesbloquearActionPerformed
        int filaSeleccionada = tblUsuarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla primero.");
            return;
        }

        String username = tblUsuarios.getValueAt(filaSeleccionada, 0).toString();
        if (servicio.desbloquearUsuario(username)) {
            JOptionPane.showMessageDialog(this, "Usuario '" + username + "' desbloqueado correctamente.");
            cargarTablaUsuarios();
        } else {
            JOptionPane.showMessageDialog(this, "El usuario '" + username + "' no se encuentra bloqueado.");
        }
        
    }//GEN-LAST:event_btnDesbloquearActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        servicio.cerrarSesion();
        new FrmLogin(servicio).setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    public static void main(String args[]) 
    {

        java.awt.EventQueue.invokeLater(() -> new FrmAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnDesbloquear;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JTable tblUsuarios;
    // End of variables declaration//GEN-END:variables
}
