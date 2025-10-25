package Logica;

public class Gran_Premio {

    private String nombre;
    private String circuito;
    private String fecha;
    private Ronda q1;
    private Ronda q2;
    private Ronda q3;

    public Gran_Premio(String nombre, String circuito, String fecha, Ronda q1, Ronda q2, Ronda q3) {
        this.nombre = nombre;
        this.circuito = circuito;
        this.fecha = fecha;
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
    }

    public Gran_Premio(String nombre, String circuito, String fecha) {
        this.nombre = nombre;
        this.circuito = circuito;
        this.fecha = fecha;
        this.q1 = new Ronda("Q1");
        this.q2 = new Ronda("Q2");
        this.q3 = new Ronda("Q3");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCircuito() {
        return circuito;
    }

    public void setCircuito(String circuito) {
        this.circuito = circuito;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Ronda getQ1() {
        return q1;
    }

    public void setQ1(Ronda q1) {
        this.q1 = q1;
    }

    public Ronda getQ2() {
        return q2;
    }

    public void setQ2(Ronda q2) {
        this.q2 = q2;
    }

    public Ronda getQ3() {
        return q3;
    }

    public void setQ3(Ronda q3) {
        this.q3 = q3;
    }

    @Override
    public String toString() {
        return "Gran Premio de " + nombre + "|Circuito: " + circuito + "| |Fecha: " + fecha + "|\n" + "Ronda Q1:\n" + q1 + "\n" + "Ronda Q2:\n" + q2 + "\n" + "Ronda Q3:\n" + q3;
    }
    
}
