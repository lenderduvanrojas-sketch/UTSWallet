package util;

// Validaciones reutilizables para todos los formularios
public class Validador {

    public static boolean vacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    // El ; se usa para separar datos en los archivos, asi que no se permite
    public static boolean tienePuntoYComa(String texto) {
        return texto.contains(";");
    }

    public static boolean soloNumeros(String texto) {
        return texto.matches("[0-9]+");
    }

    public static boolean correoValido(String correo) {
        return correo.matches("[^@\\s;]+@[^@\\s;]+\\.[^@\\s;]+");
    }
}