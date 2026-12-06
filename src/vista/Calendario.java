/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import modelo.Novedad;
import persistencia.GestorCuentas;
import persistencia.GestorNovedades;
import util.Tema;
/**
 *
 * @author duvan
 */
public class Calendario extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Calendario.class.getName());
     private YearMonth mesActual = YearMonth.now();

    /**
     * Creates new form Calendario
     */
    
    public Calendario() {
        initComponents();
        setTitle("UTSWallet - Calendario de eventos");
        setLocationRelativeTo(null);
 
        Tema.aplicar(this);
        Tema.titulo(lblTitulo, 28);
        Tema.titulo(lblMes, 20);
 
        txtDetalle.setEditable(false);
        txtDetalle.setLineWrap(true);
        txtDetalle.setWrapStyleWord(true);
 
        dibujarCalendario();
    }
 
    // Arma la cuadricula del mes: encabezados, dias vacios y un boton por dia
    private void dibujarCalendario() {
        boolean oscuro = Tema.isOscuro();
        Color colorTexto = oscuro ? Color.WHITE : new Color(33, 33, 33);
        Color colorDia = oscuro ? new Color(55, 55, 55) : new Color(235, 235, 235);
 
        pnlCalendario.removeAll();
        pnlCalendario.setLayout(new java.awt.GridLayout(0, 7, 4, 4));
 
        // Encabezados: Lun a Dom
        String[] encabezados = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};
        for (String nombre : encabezados) {
            JLabel l = new JLabel(nombre, SwingConstants.CENTER);
            l.setForeground(colorTexto);
            l.setFont(l.getFont().deriveFont(Font.BOLD));
            pnlCalendario.add(l);
        }
 
        // Espacios vacios antes del dia 1 (lunes = 1, domingo = 7)
        int vacios = mesActual.atDay(1).getDayOfWeek().getValue() - 1;
        for (int i = 0; i < vacios; i++) {
            pnlCalendario.add(new JLabel(""));
        }
 
                // Una celda por cada dia del mes
        for (int dia = 1; dia <= mesActual.lengthOfMonth(); dia++) {
            LocalDate fecha = mesActual.atDay(dia);
            JLabel celda = new JLabel(String.valueOf(dia), SwingConstants.CENTER);
            celda.setOpaque(true);
            celda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            if (!novedadesDe(fecha).isEmpty()) {
                celda.setBackground(Tema.ROJO);
                celda.setForeground(Color.WHITE);
            } else {
                celda.setBackground(colorDia);
                celda.setForeground(colorTexto);
            }
            if (fecha.equals(LocalDate.now())) {
                celda.setFont(celda.getFont().deriveFont(Font.BOLD, 16f));
            }

            celda.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    mostrarDia(fecha);
                }
            });
            pnlCalendario.add(celda);
        }
        
        String nombreMes = mesActual.getMonth().getDisplayName(TextStyle.FULL,
                Locale.forLanguageTag("es-CO"));
        nombreMes = nombreMes.substring(0, 1).toUpperCase() + nombreMes.substring(1);
        lblMes.setText(nombreMes + " " + mesActual.getYear());

        pnlCalendario.revalidate();
        pnlCalendario.repaint();
        mostrarMes();
    }
 
    private ArrayList<Novedad> novedadesDe(LocalDate fecha) {
        ArrayList<Novedad> lista = new ArrayList<Novedad>();
        for (Novedad n : GestorNovedades.getNovedades()) {
            if (n.getFecha().equals(fecha)) {
                lista.add(n);
            }
        }
        return lista;
    }
 
    // Muestra los eventos de un dia
    private void mostrarDia(LocalDate fecha) {
        String yo = GestorCuentas.getActual().getUsuario();
        ArrayList<Novedad> lista = novedadesDe(fecha);
        String fechaTexto = fecha.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
 
        if (lista.isEmpty()) {
            txtDetalle.setText("No hay novedades el " + fechaTexto);
            return;
        }
 
        StringBuilder sb = new StringBuilder("Novedades del " + fechaTexto + ":\n");
        for (Novedad n : lista) {
            sb.append("\n- ").append(n.getNombre());
            sb.append(n.getDuts() > 0 ? " (" + n.getDuts() + " DUTS)" : " (no otorga DUTS)");
            if (GestorNovedades.estaInscrito(n.getId(), yo)) {
                sb.append(" - Inscrito");
            }
            sb.append("\n  ").append(n.getDescripcion());
            sb.append("\n  Condiciones: ").append(n.getCondiciones()).append("\n");
        }
        txtDetalle.setText(sb.toString());
        txtDetalle.setCaretPosition(0);
    }
 
    // Resumen de todas las novedades del mes
    private void mostrarMes() {
        StringBuilder sb = new StringBuilder();
        for (int dia = 1; dia <= mesActual.lengthOfMonth(); dia++) {
            for (Novedad n : novedadesDe(mesActual.atDay(dia))) {
                sb.append("Día ").append(dia).append(": ").append(n.getNombre());
                sb.append(n.getDuts() > 0 ? " (" + n.getDuts() + " DUTS)" : "").append("\n");
            }
        }
        if (sb.length() == 0) {
            txtDetalle.setText("No hay novedades este mes");
        } else {
            txtDetalle.setText("Novedades del mes:\n\n" + sb);
        }
        txtDetalle.setCaretPosition(0);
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
        btnAnterior = new javax.swing.JButton();
        lblMes = new javax.swing.JLabel();
        btnSiguiente = new javax.swing.JButton();
        btnHoy = new javax.swing.JButton();
        pnlCalendario = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Calendario de eventos");

        btnAnterior.setText("<");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);

        lblMes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMes.setText("Mes");

        btnSiguiente.setText(">");
        btnSiguiente.addActionListener(this::btnSiguienteActionPerformed);

        btnHoy.setText("Hoy");
        btnHoy.addActionListener(this::btnHoyActionPerformed);

        javax.swing.GroupLayout pnlCalendarioLayout = new javax.swing.GroupLayout(pnlCalendario);
        pnlCalendario.setLayout(pnlCalendarioLayout);
        pnlCalendarioLayout.setHorizontalGroup(
            pnlCalendarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlCalendarioLayout.setVerticalGroup(
            pnlCalendarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 371, Short.MAX_VALUE)
        );

        txtDetalle.setColumns(20);
        txtDetalle.setRows(5);
        txtDetalle.setText("\n");
        jScrollPane1.setViewportView(txtDetalle);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblMes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHoy, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAnterior, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 96, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                    .addComponent(pnlCalendario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblTitulo)
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(btnAnterior)
                        .addGap(39, 39, 39)
                        .addComponent(lblMes, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(btnSiguiente)
                        .addGap(40, 40, 40)
                        .addComponent(btnHoy)
                        .addGap(35, 35, 35)
                        .addComponent(btnVolver))
                    .addComponent(pnlCalendario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        // TODO add your handling code here:
        
        mesActual = mesActual.minusMonths(1);
        dibujarCalendario();
 
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteActionPerformed
        // TODO add your handling code here:
        mesActual = mesActual.plusMonths(1);
        dibujarCalendario();
        
        
    }//GEN-LAST:event_btnSiguienteActionPerformed

    private void btnHoyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHoyActionPerformed
        // TODO add your handling code here:
        
        
        mesActual = YearMonth.now();
        dibujarCalendario();
    }//GEN-LAST:event_btnHoyActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Calendario().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnHoy;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMes;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCalendario;
    private javax.swing.JTextArea txtDetalle;
    // End of variables declaration//GEN-END:variables
}
