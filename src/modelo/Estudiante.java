package modelo;

public class Estudiante extends Persona {

    private String programa;
    private int semestre;
    private String modalidad; // Tecnico, Tecnologo, Ingenieria, Posgrado, Virtual

    public Estudiante(String nombre, String documento, String correo,
            String programa, int semestre, String modalidad) {
        super(nombre, documento, correo);
        this.programa = programa;
        this.semestre = semestre;
        this.modalidad = modalidad;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    @Override
    public String getTipoUsuario() {
        return "Estudiante";
    }

    @Override
    public String getDetalle() {
        return modalidad + " - " + programa + " (semestre " + semestre + ")";
    }

    @Override
    public String datosExtraParaArchivo() {
        return programa + ";" + semestre + ";" + modalidad;
    }
}
