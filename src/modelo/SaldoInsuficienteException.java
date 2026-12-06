package modelo;

// Excepcion propia: se lanza cuando se intenta gastar mas DUTS de los que hay
public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
