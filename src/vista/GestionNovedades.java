/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cuenta;
import modelo.Inscripcion;
import modelo.Movimiento;
import modelo.Novedad;
import persistencia.GestorCuentas;
import persistencia.GestorMovimientos;
import persistencia.GestorNovedades;
import util.Tema;
import util.Validador;
 
/**
 *
 * @author duvan
 */
public class GestionNovedades extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionNovedades.class.getName());
    private ArrayList<Novedad> lista = new ArrayList<Novedad>();

    /**
     * Creates new form GestionNovedades
     */
    public GestionNovedades() {
        initComponents();
        setTitle("UTSWallet - Gestión de novedades");
        setLocationRelativeTo(null);
 
        // Al seleccionar una fila se llena el formulario
        tblNovedades.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                llenarFormulario();
            }
        });
 
        cargarTabla();
        Tema.aplicar(this);
        Tema.titulo(lblTitulo, 28);
    }
 
    private void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID", "Novedad", "Fecha", "DUTS", "Inscritos"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
 
        lista = new ArrayList<Novedad>(GestorNovedades.getNovedades());
        lista.sort(Comparator.comparing(Novedad::getFecha));
 
        for (Novedad n : lista) {
            int inscritos = GestorNovedades.inscripcionesDe(n.getId()).size();
            modelo.addRow(new Object[]{n.getId(), n.getNombre(), n.getFechaTexto(),
                n.getDuts(), inscritos});
        }
        tblNovedades.setModel(modelo);
    }
 
    private void llenarFormulario() {
        int fila = tblNovedades.getSelectedRow();
        if (fila < 0 || fila >= lista.size()) {
            return;
        }
        Novedad n = lista.get(fila);
        txtNombre.setText(n.getNombre());
        txtFecha.setText(n.getFechaTexto());
        txtDuts.setText(String.valueOf(n.getDuts()));
        txtDescripcion.setText(n.getDescripcion());
        txtCondiciones.setText(n.getCondiciones());
    }
 
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtFecha.setText("");
        txtDuts.setText("");
        txtDescripcion.setText("");
        txtCondiciones.setText("");
        tblNovedades.clearSelection();
    }
 
    // Lee y valida el formulario. Si algo esta mal muestra el mensaje y devuelve null
    private Novedad leerFormulario(int id) {
        String nombre = txtNombre.getText().trim();
        String fechaTexto = txtFecha.getText().trim();
        String dutsTexto = txtDuts.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String condiciones = txtCondiciones.getText().trim();
 
        if (Validador.vacio(nombre) || Validador.vacio(fechaTexto) || Validador.vacio(dutsTexto)
                || Validador.vacio(descripcion) || Validador.vacio(condiciones)) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return null;
        }
 
        if (Validador.tienePuntoYComa(nombre) || Validador.tienePuntoYComa(descripcion)
                || Validador.tienePuntoYComa(condiciones)) {
            JOptionPane.showMessageDialog(this, "No se permite el símbolo ; en los campos",
                    "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
 
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaTexto, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Fecha inválida. Use el formato dd/MM/yyyy, por ejemplo 15/12/2026",
                    "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
 
        int duts;
        try {
            duts = Integer.parseInt(dutsTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Los DUTS deben ser un número entero",
                    "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (duts < 0) {
            JOptionPane.showMessageDialog(this, "Los DUTS no pueden ser negativos (use 0 si no otorga)",
                    "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
 
        return new Novedad(id, nombre, fecha, duts, descripcion, condiciones);
    }
 

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNovedades = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDuts = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCondiciones = new javax.swing.JTextField();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnAsistencia = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Gestión de novedades");

        tblNovedades.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblNovedades);

        jLabel2.setText("Nombre");

        jLabel3.setText("Fecha (dd/MM/yyyy)");

        jLabel4.setText("DUTS que otorga");

        jLabel5.setText("Descripción");

        jLabel6.setText("Condiciones");

        btnCrear.setText("Crear");
        btnCrear.addActionListener(this::btnCrearActionPerformed);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnAsistencia.setText("Marcar asistencia");
        btnAsistencia.addActionListener(this::btnAsistenciaActionPerformed);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                    .addComponent(txtFecha)
                    .addComponent(txtDuts)
                    .addComponent(txtDescripcion)
                    .addComponent(txtCondiciones))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCrear)
                    .addComponent(btnAsistencia)
                    .addComponent(btnEliminar))
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVolver)
                    .addComponent(btnActualizar))
                .addGap(16, 16, 16))
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 693, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrear)
                    .addComponent(btnActualizar)
                    .addComponent(jLabel2)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEliminar)
                            .addComponent(btnLimpiar))
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsistencia)
                            .addComponent(btnVolver))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtDuts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtCondiciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        // TODO add your handling code here:
        
         Novedad nueva = leerFormulario(GestorNovedades.siguienteId());
        if (nueva == null) {
            return;
        }
 
        // Registro duplicado: mismo nombre y misma fecha
        for (Novedad n : GestorNovedades.getNovedades()) {
            if (n.getNombre().equalsIgnoreCase(nueva.getNombre())
                    && n.getFecha().equals(nueva.getFecha())) {
                JOptionPane.showMessageDialog(this, "Ya existe una novedad con ese nombre y esa fecha",
                        "Registro duplicado", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
 
        GestorNovedades.agregar(nueva);
        JOptionPane.showMessageDialog(this, "Novedad creada correctamente");
        cargarTabla();
        limpiarFormulario();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        
        int fila = tblNovedades.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una novedad de la tabla",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        Novedad existente = lista.get(fila);
        Novedad cambios = leerFormulario(existente.getId());
        if (cambios == null) {
            return;
        }
 
        existente.setNombre(cambios.getNombre());
        existente.setFecha(cambios.getFecha());
        existente.setDuts(cambios.getDuts());
        existente.setDescripcion(cambios.getDescripcion());
        existente.setCondiciones(cambios.getCondiciones());
        GestorNovedades.actualizar();
 
        JOptionPane.showMessageDialog(this, "Novedad actualizada correctamente");
        cargarTabla();
        limpiarFormulario();
        
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        
        int fila = tblNovedades.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una novedad de la tabla",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        Novedad n = lista.get(fila);
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Eliminar la novedad \"" + n.getNombre() + "\" y sus inscripciones?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
 
        GestorNovedades.eliminar(n);
        JOptionPane.showMessageDialog(this, "Novedad eliminada");
        cargarTabla();
        limpiarFormulario();
 
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        
        limpiarFormulario();
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAsistenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsistenciaActionPerformed
        // TODO add your handling code here:
        
        
        int fila = tblNovedades.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una novedad de la tabla",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        Novedad n = lista.get(fila);
 
        // Inscritos que todavia no tienen la asistencia marcada
        ArrayList<String> pendientes = new ArrayList<String>();
        for (Inscripcion i : GestorNovedades.inscripcionesDe(n.getId())) {
            if (!i.isAsistio()) {
                pendientes.add(i.getUsuario());
            }
        }
        if (pendientes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay inscritos pendientes por marcar en esta novedad",
                    "Sin pendientes", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
 
        String[] opciones = pendientes.toArray(new String[0]);
        String elegido = (String) JOptionPane.showInputDialog(this,
                "Seleccione el estudiante que asistió a " + n.getNombre() + ":",
                "Marcar asistencia", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        if (elegido == null) {
            return;
        }
 
        Inscripcion ins = GestorNovedades.buscarInscripcion(n.getId(), elegido);
        ins.setAsistio(true);
        GestorNovedades.guardarInscripciones();
 
        String mensaje = "Asistencia registrada para " + elegido;
        if (n.getDuts() > 0) {
            Cuenta cuenta = GestorCuentas.buscar(elegido);
            if (cuenta != null) {
                cuenta.depositar(n.getDuts());
                GestorCuentas.guardar();
                GestorMovimientos.registrar(new Movimiento(LocalDateTime.now(), "NOVEDAD",
                        n.getDuts(), "UTS", cuenta.getUsuario()));
                mensaje = mensaje + ". Se entregaron " + n.getDuts() + " DUTS.";
            }
        }
        JOptionPane.showMessageDialog(this, mensaje);
    }//GEN-LAST:event_btnAsistenciaActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // TODO add your handling code here:
        
        
        new Principal().setVisible(true);
        dispose();
 
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GestionNovedades().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAsistencia;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblNovedades;
    private javax.swing.JTextField txtCondiciones;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtDuts;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
