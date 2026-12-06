package persistencia;
 
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import modelo.Movimiento;
 
// Guarda y carga los movimientos en movimientos.txt
public class GestorMovimientos {
 
    private static final String ARCHIVO = "movimientos.txt";
 
    private static ArrayList<Movimiento> movimientos = new ArrayList<Movimiento>();
 
    public static ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }
 
    public static void cargar() {
        movimientos.clear();
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea = br.readLine();
            while (linea != null) {
                Movimiento m = Movimiento.desdeLinea(linea);
                if (m != null) {
                    movimientos.add(m);
                }
                linea = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ARCHIVO);
        }
    }
 
    public static void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Movimiento m : movimientos) {
                pw.println(m.aLinea());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + ARCHIVO);
        }
    }
 
    public static void registrar(Movimiento m) {
        movimientos.add(m);
        guardar();
    }
 
    // Movimientos donde el usuario envio o recibio DUTS
    public static ArrayList<Movimiento> deUsuario(String usuario) {
        ArrayList<Movimiento> lista = new ArrayList<Movimiento>();
        for (Movimiento m : movimientos) {
            if (m.getOrigen().equalsIgnoreCase(usuario) || m.getDestino().equalsIgnoreCase(usuario)) {
                lista.add(m);
            }
        }
        return lista;
    }
}
 