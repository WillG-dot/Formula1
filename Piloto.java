package Logica;

public class Piloto {

    private String nombre;
    private String equipo;
    private int numero;

    public Piloto(String nombre, String equipo, int numero) {
        this.nombre = nombre;
        this.equipo = equipo;
        this.numero = numero;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "|Piloto: " + nombre + "| |Equipo: " + equipo + "| |Numero: " + numero;
    }

}
