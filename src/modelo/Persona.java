package modelo;

// Clase abstracta: no se crean "Persona" a secas, sino Estudiante o Administrativo
public abstract class Persona {

    private String nombre;
    private String documento;
    private String correo;

    public Persona(String nombre, String documento, String correo) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Polimorfismo: cada hijo lo implementa a su manera
    public abstract String getTipoUsuario();

    public abstract String getDetalle();

    // Parte del archivo que cada hijo agrega al final
    public abstract String datosExtraParaArchivo();
}
