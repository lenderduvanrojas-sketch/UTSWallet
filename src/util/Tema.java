package util;
 
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
 
// Maneja el color rojo de UTSWallet y el modo claro / oscuro desde un solo lugar
public class Tema {
 
    public static final Color ROJO = new Color(200, 16, 46);
 
    private static boolean oscuro = false;
 
    public static boolean isOscuro() {
        return oscuro;
    }
 
    public static void setOscuro(boolean valor) {
        oscuro = valor;
    }
 
    // Cambia entre modo claro y oscuro (la ventana debe volver a llamar aplicar)
    public static void alternar() {
        oscuro = !oscuro;
    }
 
    private static Color fondo() {
        return oscuro ? new Color(30, 30, 30) : Color.WHITE;
    }
 
    private static Color fondoCampo() {
        return oscuro ? new Color(55, 55, 55) : new Color(245, 245, 245);
    }
 
    private static Color texto() {
        return oscuro ? Color.WHITE : new Color(33, 33, 33);
    }
 
    // Pinta toda la ventana segun el modo actual
    public static void aplicar(JFrame ventana) {
        ventana.getContentPane().setBackground(fondo());
        recorrer(ventana.getContentPane());
    }
 
    // Para los titulos grandes de cada ventana
    public static void titulo(JLabel etiqueta, int tamano) {
        etiqueta.setForeground(ROJO);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, tamano));
    }
 
    private static void recorrer(Container contenedor) {
        for (Component c : contenedor.getComponents()) {
            if (c instanceof JButton) {
                JButton b = (JButton) c;
                b.setBackground(ROJO);
                b.setForeground(Color.WHITE);
                b.setOpaque(true);
                b.setBorderPainted(false);
                b.setFocusPainted(false);
            } else if (c instanceof JLabel) {
                c.setForeground(texto());
            } else if (c instanceof JCheckBox) {
                c.setBackground(fondo());
                c.setForeground(texto());
            } else if (c instanceof JTextField || c instanceof JPasswordField
                    || c instanceof JComboBox || c instanceof JTextArea) {
                c.setBackground(fondoCampo());
                c.setForeground(texto());
            } else if (c instanceof JTable) {
                c.setBackground(fondoCampo());
                c.setForeground(texto());
            } else if (c instanceof JPanel) {
                c.setBackground(fondo());
            }
            if (c instanceof JPanel || c instanceof JScrollPane) {
                recorrer((Container) c);
            }
            if (c instanceof JScrollPane) {
                JScrollPane sp = (JScrollPane) c;
                sp.getViewport().setBackground(fondo());
                Component vista = sp.getViewport().getView();
                if (vista instanceof JTable) {
                    JTable t = (JTable) vista;
                    t.setBackground(fondoCampo());
                    t.setForeground(texto());
                    t.getTableHeader().setBackground(ROJO);
                    t.getTableHeader().setForeground(Color.WHITE);
                } else if (vista instanceof JTextArea) {
                    vista.setBackground(fondoCampo());
                    vista.setForeground(texto());
                }
            }
        }
    }
}
 