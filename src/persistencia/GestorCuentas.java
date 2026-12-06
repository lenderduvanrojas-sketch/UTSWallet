package persistencia;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import modelo.Cuenta;

// Guarda y carga las cuentas en cuentas.txt, y recuerda quien inicio sesion
public class GestorCuentas {

    private static final String ARCHIVO = "cuentas.txt";

    private static ArrayList<Cuenta> cuentas = new ArrayList<Cuenta>();
    private static Cuenta actual = null;

    public static ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }

    public static Cuenta getActual() {
        return actual;
    }

    public static void cerrarSesion() {
        actual = null;
    }

    public static void cargar() {
        cuentas.clear();
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea = br.readLine();
            while (linea != null) {
                Cuenta c = Cuenta.desdeLinea(linea);
                if (c != null) {
                    cuentas.add(c);
                }
                linea = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ARCHIVO);
        }
    }

    public static void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Cuenta c : cuentas) {
                pw.println(c.aLinea());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + ARCHIVO);
        }
    }

    public static Cuenta buscar(String usuario) {
        for (Cuenta c : cuentas) {
            if (c.getUsuario().equalsIgnoreCase(usuario)) {
                return c;
            }
        }
        return null;
    }

    // Devuelve la cuenta si usuario y clave son correctos; si no, null
    public static Cuenta iniciarSesion(String usuario, String contrasena) {
        Cuenta c = buscar(usuario);
        if (c != null && c.getContrasena().equals(contrasena)) {
            actual = c;
            return c;
        }
        return null;
    }
}