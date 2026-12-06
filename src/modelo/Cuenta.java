package modelo;

// Une a la persona con su usuario, clave y saldo de DUTS
public class Cuenta implements Persistible {

    private String usuario;
    private String contrasena;
    private double saldo;
    private Persona persona;

    public Cuenta(String usuario, String contrasena, double saldo, Persona persona) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.saldo = saldo;
        this.persona = persona;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
        saldo = saldo + monto;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Tiene " + saldo + " DUTS");
        }
        saldo = saldo - monto;
    }

    // Formato: usuario;clave;saldo;tipo;nombre;documento;correo;datos extra del tipo
    @Override
    public String aLinea() {
        return usuario + ";" + contrasena + ";" + saldo + ";" + persona.getTipoUsuario() + ";"
                + persona.getNombre() + ";" + persona.getDocumento() + ";" + persona.getCorreo() + ";"
                + persona.datosExtraParaArchivo();
    }

    // Reconstruye una cuenta desde una linea del archivo (null si la linea esta mal)
    public static Cuenta desdeLinea(String linea) {
        String[] p = linea.split(";");
        try {
            Persona persona;
            if (p[3].equals("Estudiante") && p.length == 10) {
                persona = new Estudiante(p[4], p[5], p[6], p[7], Integer.parseInt(p[8]), p[9]);
            } else if (p[3].equals("Administrativo") && p.length == 8) {
                persona = new Administrativo(p[4], p[5], p[6], p[7]);
            } else {
                return null;
            }
            return new Cuenta(p[0], p[1], Double.parseDouble(p[2]), persona);
        } catch (Exception e) {
            return null;
        }
    }
}
