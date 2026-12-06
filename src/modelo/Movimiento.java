package modelo;
 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
// Un movimiento de DUTS: una transferencia entre usuarios (o DUTS ganados en una novedad)
public class Movimiento implements Persistible {
 
    private LocalDateTime fecha;
    private String tipo;     // TRANSFERENCIA, NOVEDAD
    private double monto;
    private String origen;   // usuario que envia
    private String destino;  // usuario que recibe
 
    public Movimiento(LocalDateTime fecha, String tipo, double monto, String origen, String destino) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.monto = monto;
        this.origen = origen;
        this.destino = destino;
    }
 
    public LocalDateTime getFecha() {
        return fecha;
    }
 
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
 
    public String getTipo() {
        return tipo;
    }
 
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
 
    public double getMonto() {
        return monto;
    }
 
    public void setMonto(double monto) {
        this.monto = monto;
    }
 
    public String getOrigen() {
        return origen;
    }
 
    public void setOrigen(String origen) {
        this.origen = origen;
    }
 
    public String getDestino() {
        return destino;
    }
 
    public void setDestino(String destino) {
        this.destino = destino;
    }
 
    public String getFechaTexto() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
 
    // Formato: fecha;tipo;monto;origen;destino
    @Override
    public String aLinea() {
        return fecha + ";" + tipo + ";" + monto + ";" + origen + ";" + destino;
    }
 
    // Reconstruye un movimiento desde una linea del archivo (null si esta mal)
    public static Movimiento desdeLinea(String linea) {
        String[] p = linea.split(";");
        if (p.length != 5) {
            return null;
        }
        try {
            return new Movimiento(LocalDateTime.parse(p[0]), p[1],
                    Double.parseDouble(p[2]), p[3], p[4]);
        } catch (Exception e) {
            return null;
        }
    }
}
 