package persistencia;
 
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Inscripcion;
import modelo.Novedad;
import modelo.Persistible;
 
// Guarda y carga las novedades (novedades.txt) y las inscripciones (inscripciones.txt)
public class GestorNovedades {
 
    private static final String ARCHIVO_NOVEDADES = "novedades.txt";
    private static final String ARCHIVO_INSCRIPCIONES = "inscripciones.txt";
 
    private static ArrayList<Novedad> novedades = new ArrayList<Novedad>();
    private static ArrayList<Inscripcion> inscripciones = new ArrayList<Inscripcion>();
 
    public static ArrayList<Novedad> getNovedades() {
        return novedades;
    }
 
    public static ArrayList<Inscripcion> getInscripciones() {
        return inscripciones;
    }
 
    // ---------- Cargar ----------
 
    public static void cargar() {
        novedades.clear();
        inscripciones.clear();
 
        // Si es la primera vez, se crean las novedades iniciales
        if (!new File(ARCHIVO_NOVEDADES).exists()) {
            crearIniciales();
            guardarNovedades();
        } else {
            for (String linea : leerLineas(ARCHIVO_NOVEDADES)) {
                Novedad n = Novedad.desdeLinea(linea);
                if (n != null) {
                    novedades.add(n);
                }
            }
        }
 
        for (String linea : leerLineas(ARCHIVO_INSCRIPCIONES)) {
            Inscripcion i = Inscripcion.desdeLinea(linea);
            if (i != null) {
                inscripciones.add(i);
            }
        }
    }
 
    private static void crearIniciales() {
        novedades.add(new Novedad(1, "Semana de la Ciencia", LocalDate.of(2026, 11, 18), 500,
                "Charlas, talleres y exposiciones de proyectos cientificos de la institucion.",
                "Asistir a minimo 2 actividades y registrar la asistencia en el evento."));
        novedades.add(new Novedad(2, "Feria Empresarial", LocalDate.of(2026, 11, 25), 300,
                "Encuentro con empresas de la region, con oportunidades de practicas y empleo.",
                "Llevar hoja de vida impresa y registrarse en la entrada."));
        novedades.add(new Novedad(3, "Emprendimiento Uteista", LocalDate.of(2026, 12, 2), 400,
                "Muestra de ideas de negocio creadas por estudiantes de las UTS.",
                "Presentar una idea de negocio o asistir a toda la jornada."));
        novedades.add(new Novedad(4, "Jornada de Ingenieria UTS", LocalDate.of(2026, 12, 9), 600,
                "Conferencias y concursos de los programas de ingenieria.",
                "Estar inscrito con anticipacion y asistir al menos 3 horas."));
        novedades.add(new Novedad(5, "Charla de Bienestar Universitario", LocalDate.of(2026, 11, 20), 0,
                "Charla informativa sobre servicios de bienestar para los estudiantes.",
                "Evento libre. No otorga DUTS."));
    }
 
    // ---------- Guardar ----------
 
    public static void guardarNovedades() {
        escribir(ARCHIVO_NOVEDADES, novedades);
    }
 
    public static void guardarInscripciones() {
        escribir(ARCHIVO_INSCRIPCIONES, inscripciones);
    }
 
    // Sirve para cualquier lista de objetos Persistible (polimorfismo)
    private static void escribir(String archivo, List<? extends Persistible> datos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
            for (Persistible p : datos) {
                pw.println(p.aLinea());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + archivo);
        }
    }
 
    private static List<String> leerLineas(String archivo) {
        List<String> lineas = new ArrayList<String>();
        File f = new File(archivo);
        if (!f.exists()) {
            return lineas;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea = br.readLine();
            while (linea != null) {
                lineas.add(linea);
                linea = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + archivo);
        }
        return lineas;
    }
 
    // ---------- Consultas ----------
 
    public static Novedad buscarPorId(int id) {
        for (Novedad n : novedades) {
            if (n.getId() == id) {
                return n;
            }
        }
        return null;
    }
 
    public static int siguienteId() {
        int max = 0;
        for (Novedad n : novedades) {
            if (n.getId() > max) {
                max = n.getId();
            }
        }
        return max + 1;
    }
 
    public static Inscripcion buscarInscripcion(int idNovedad, String usuario) {
        for (Inscripcion i : inscripciones) {
            if (i.getIdNovedad() == idNovedad && i.getUsuario().equalsIgnoreCase(usuario)) {
                return i;
            }
        }
        return null;
    }
 
    public static boolean estaInscrito(int idNovedad, String usuario) {
        return buscarInscripcion(idNovedad, usuario) != null;
    }
 
    // ---------- Inscribir / cancelar ----------
 
    public static void inscribir(int idNovedad, String usuario) {
        inscripciones.add(new Inscripcion(idNovedad, usuario, false));
        guardarInscripciones();
    }
 
    public static void cancelar(int idNovedad, String usuario) {
        Inscripcion i = buscarInscripcion(idNovedad, usuario);
        if (i != null) {
            inscripciones.remove(i);
            guardarInscripciones();
        }
    }
 
    // ---------- CRUD de novedades (para el administrativo) ----------
 
    public static void agregar(Novedad n) {
        novedades.add(n);
        guardarNovedades();
    }
 
    // Las novedades se modifican directamente en la lista, solo falta guardar
    public static void actualizar() {
        guardarNovedades();
    }
 
    // Al eliminar una novedad tambien se eliminan sus inscripciones
    public static void eliminar(Novedad n) {
        novedades.remove(n);
        inscripciones.removeIf(i -> i.getIdNovedad() == n.getId());
        guardarNovedades();
        guardarInscripciones();
    }
 
    public static ArrayList<Inscripcion> inscripcionesDe(int idNovedad) {
        ArrayList<Inscripcion> lista = new ArrayList<Inscripcion>();
        for (Inscripcion i : inscripciones) {
            if (i.getIdNovedad() == idNovedad) {
                lista.add(i);
            }
        }
        return lista;
    }
}
 