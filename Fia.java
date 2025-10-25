package Logica;

import Estructura_De_Datos.*;

public class Fia {

    private FLista_Doble grandes_Premios;
    private FLista_Doble pilotos;

    public Fia(FLista_Doble grandes_Premios, FLista_Doble pilotos) {
        this.grandes_Premios = grandes_Premios;
        this.pilotos = pilotos;
    }

    public Fia() {
        this.grandes_Premios = null;
        this.pilotos = null;
    }

    public FLista_Doble getGrandes_Premios() {
        return grandes_Premios;
    }

    public void setGrandes_Premios(FLista_Doble grandes_Premios) {
        this.grandes_Premios = grandes_Premios;
    }

    public FLista_Doble getPilotos() {
        return pilotos;
    }

    public void setPilotos(FLista_Doble pilotos) {
        this.pilotos = pilotos;
    }

    @Override
    public String toString() {
        return "Grandes Premios de la Temporada:\n" + grandes_Premios.Mostrar_Lista() + "\n" + "Pilotos de la Temporada:\n" + pilotos.Mostrar_Lista();
    }

    /**
     * Crea un nuevo Gran Premio
     *
     * @param nombre
     * @param circuito
     * @param fecha
     */
    public void registrarGranPremio(String nombre, String circuito, String fecha) {

        grandes_Premios.Ingresar_Primero(new Gran_Premio(nombre, circuito, fecha));

    }

    /**
     * Elimina Gran Premio
     *
     * @param gpE Busca el objeto para eliminarlo
     */
    public void eliminarGranPremio(Gran_Premio gpE) {
        if (grandes_Premios != null && !grandes_Premios.Vacia()) {
            FNodo_Do nodo = grandes_Premios.getPrimero();
            while (nodo != null) {
                Gran_Premio gp = (Gran_Premio) nodo.getDato();
                if (gp == gpE) {
                    grandes_Premios.Eliminar_Intermedio_Lista(gp);
                    return;
                }
                nodo = nodo.getSiguiente();
            }
        }
    }

    /**
     * Agrega un nuevo piloto a la lista de Participantes
     *
     * @param nombre
     * @param equipo
     * @param numero
     */
    public void agregarPiloto(String nombre, String equipo, int numero) {
        pilotos.Ingresar_Primero(new Piloto(nombre, equipo, numero));

    }

    /**
     * Elimina a un piloto
     *
     * @param piloto Elimina buscando al objeto
     */
    public void eliminarPiloto(Piloto piloto) {
        if (pilotos != null && !pilotos.Vacia()) {
            FNodo_Do nodo = pilotos.getPrimero();
            while (nodo != null) {
                Piloto p = (Piloto) nodo.getDato();
                if (p == piloto) {
                    pilotos.Eliminar_Intermedio_Lista(p);
                    return;
                }
                nodo = nodo.getSiguiente();
            }
        }
    }

}
