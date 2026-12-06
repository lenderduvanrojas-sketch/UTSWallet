package modelo;

public class Administrativo extends Persona {

    private String cargo; // Decano, Rector, Coordinador, etc.

    public Administrativo(String nombre, String documento, String correo, String cargo) {
        super(nombre, documento, correo);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String getTipoUsuario() {
        return "Administrativo";
    }

    @Override
    public String getDetalle() {
        return "Cargo: " + cargo;
    }

    @Override
    public String datosExtraParaArchivo() {
        return cargo;
    }
}
