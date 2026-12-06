package modelo;
 
// Relaciona a un usuario con una novedad en la que se inscribio
public class Inscripcion implements Persistible {
 
    private int idNovedad;
    private String usuario;
    private boolean asistio; // el administrador lo marca para entregar los DUTS
 
    public Inscripcion(int idNovedad, String usuario, boolean asistio) {
        this.idNovedad = idNovedad;
        this.usuario = usuario;
        this.asistio = asistio;
    }
 
    public int getIdNovedad() {
        return idNovedad;
    }
 
    public void setIdNovedad(int idNovedad) {
        this.idNovedad = idNovedad;
    }
 
    public String getUsuario() {
        return usuario;
    }
 
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
 
    public boolean isAsistio() {
        return asistio;
    }
 
    public void setAsistio(boolean asistio) {
        this.asistio = asistio;
    }
 
    // Formato: idNovedad;usuario;asistio
    @Override
    public String aLinea() {
        return idNovedad + ";" + usuario + ";" + asistio;
    }
 
    public static Inscripcion desdeLinea(String linea) {
        String[] p = linea.split(";");
        if (p.length != 3) {
            return null;
        }
        try {
            return new Inscripcion(Integer.parseInt(p[0]), p[1], Boolean.parseBoolean(p[2]));
        } catch (Exception e) {
            return null;
        }
    }
}