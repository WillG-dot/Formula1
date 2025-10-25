package Logica;

import Estructura_De_Datos.*;

public class Participante {

    private Piloto piloto;
    private FPila tiempo;
    private double tiempoTop;

    public Participante(Piloto piloto, FPila tiempos, double tiempoTop) {
        this.piloto = piloto;
        this.tiempo = tiempos;
        this.tiempoTop = tiempoTop;
    }

    public Participante(Piloto piloto) {
        this.piloto = piloto;
        this.tiempo = new FPila();
        this.tiempoTop = 0.0;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    public FPila getTiempos() {
        return tiempo;
    }

    public void setTiempos(FPila tiempos) {
        this.tiempo = tiempos;
    }

    public double getTiempoTop() {
        return tiempoTop;
    }

    public void setTiempoTop(double tiempoTop) {
        this.tiempoTop = tiempoTop;
    }

    @Override
    public String toString() {
        return "|Piloto: " + piloto + "| |Menor Tiempo: " + tiempoTop + "| |Tiempos:\n" + tiempo.MostrarPila() + "|";
    }

    /**
     * Registra tiempos y cambia el tiempoTop si es menor a este
     *
     * @param nuevo Nuevo tiempo
     */
    public void registrarTiempo(double nuevo) {
        tiempo.Apilar(nuevo);
        if (tiempoTop == 0.0 || nuevo < tiempoTop) {
            tiempoTop = nuevo;
        }
    }

    /**
     * Actualiza el TiempoTop si es eliminado
     */
    public void actualizarTiempoTop() {
        if (!tiempo.Vacia()) {
            FNodo nodo = tiempo.getCima();
            double tMenor = (double) nodo.getDato();
            while (nodo != null) {
                double time = (double) nodo.getDato();
                if (time < tMenor) {
                    tMenor = time;
                }
                nodo = nodo.getSiguiente();
            }
            tiempoTop = tMenor;
        } else {
            tiempoTop = 0.0;
        }
    }
}
