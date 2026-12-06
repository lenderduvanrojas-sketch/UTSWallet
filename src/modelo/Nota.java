package modelo;
 
// Una nota de una materia con el porcentaje que vale en la nota final
public class Nota {
 
    private double valor;       // de 0 a 5
    private double porcentaje;  // de 1 a 100
 
    public Nota(double valor, double porcentaje) {
        this.valor = valor;
        this.porcentaje = porcentaje;
    }
 
    public double getValor() {
        return valor;
    }
 
    public void setValor(double valor) {
        this.valor = valor;
    }
 
    public double getPorcentaje() {
        return porcentaje;
    }
 
    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }
 
    // Cuanto suma esta nota a la definitiva (ej: 4.0 al 30% aporta 1.2)
    public double getAporte() {
        return valor * porcentaje / 100;
    }
}
 