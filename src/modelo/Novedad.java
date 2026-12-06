package modelo;
 
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
 
// Un evento institucional de las UTS. Si "duts" es 0, no otorga DUTS.
public class Novedad implements Persistible {
 
    private int id;
    private String nombre;
    private LocalDate fecha;
    private int duts;
    private String descripcion;
    private String condiciones;
 
    public Novedad(int id, String nombre, LocalDate fecha, int duts,
            String descripcion, String condiciones) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.duts = duts;
        this.descripcion = descripcion;
        this.condiciones = condiciones;
    }
 
    public int getId() {
        return id;
    }
 
    public void setId(int id) {
        this.id = id;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public LocalDate getFecha() {
        return fecha;
    }
 
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
 
    public int getDuts() {
        return duts;
    }
 
    public void setDuts(int duts) {
        this.duts = duts;
    }
 
    public String getDescripcion() {
        return descripcion;
    }
 
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
 
    public String getCondiciones() {
        return condiciones;
    }
 
    public void setCondiciones(String condiciones) {
        this.condiciones = condiciones;
    }
 
    public String getFechaTexto() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
 
    // Formato: id;nombre;fecha;duts;descripcion;condiciones
    @Override
    public String aLinea() {
        return id + ";" + nombre + ";" + fecha + ";" + duts + ";" + descripcion + ";" + condiciones;
    }
 
    public static Novedad desdeLinea(String linea) {
        String[] p = linea.split(";");
        if (p.length != 6) {
            return null;
        }
        try {
            return new Novedad(Integer.parseInt(p[0]), p[1], LocalDate.parse(p[2]),
                    Integer.parseInt(p[3]), p[4], p[5]);
        } catch (Exception e) {
            return null;
        }
    }
}