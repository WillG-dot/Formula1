package Logica;

import Estructura_De_Datos.*;

public class Ronda {

    private String nombre;
    private FCola clasificacion;//Participantes (Pilotos con tiempos)

    public Ronda(String nombre, FCola clasificacion) {
        this.nombre = nombre;
        this.clasificacion = clasificacion;
    }

    public Ronda(String nombre) {
        this.nombre = nombre;
        this.clasificacion = new FCola();
    }

    public Ronda() {
        this.nombre = nombre;
        this.clasificacion = new FCola();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public FCola getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(FCola clasificación) {
        this.clasificacion = clasificación;
    }

    @Override
    public String toString() {
        return "|Clasificacion:\n" + clasificacion.Mostrar_Cola() + '|';
    }

    /**
     * Agrega un piloto a la ronda y reorganiza de una vez la clasificación
     *
     * @param p Piloto nuevo para agregar a la ronda
     */
    public void agregarPiloto(Piloto p) {
        Participante nuevo = new Participante(p);
        clasificacion.Encolar(nuevo);
        reordenarClasificacion();
    }

    /**
     * Elimina participante de la carrera
     *
     * @param p
     */
    public void eliminarPiloto(Participante p) {
        if (clasificacion != null && !clasificacion.Vacia()) {
            FNodo nodo = getClasificacion().getPrimero();
            while (nodo != null) {
                Participante par = (Participante) nodo.getDato();
                if (par == p) {
                    clasificacion.Eliminar_Intermedio_Cola(par);
                    reordenarClasificacion();
                    return;
                }
                nodo = nodo.getSiguiente();
            }
        }
    }

    /**
     * Regsitra un nuevo tiempo al participante y reorganiza clasfifiacion
     *
     * @param piloto piloto
     * @param time tiempo
     */
    public void registrarTiempo(Participante piloto, double time) {
        if (!clasificacion.Vacia()) {
            FNodo nodo = clasificacion.getPrimero();
            while (nodo != null) {
                Participante p = (Participante) nodo.getDato();
                if (p == piloto) {
                    p.registrarTiempo(time);
                    reordenarClasificacion();
                    return;
                }
                nodo = nodo.getSiguiente();
            }
        }
    }

    /**
     * Elimina cualquier tiempo segun el participante, si es TiempoTop se
     * reorganiza su TiempoTop
     *
     * @param par
     * @param tiempo
     */
    public void eliminarTiempo(Participante par, double tiempo) {
        if (!clasificacion.Vacia()) {
            FNodo nodo = clasificacion.getPrimero();

            while (nodo != null) {
                Participante p = (Participante) nodo.getDato();
                if (par == p) {
                    FPila PilAux = p.getTiempos().Invertir_Pila();

                    while (!PilAux.Vacia()) {
                        if ((double) PilAux.getCima().getDato() != tiempo) {
                            p.getTiempos().Apilar(PilAux.getCima().getDato());
                            PilAux.Desapilar();
                        } else {
                            PilAux.Desapilar();
                        }
                    }
                    p.actualizarTiempoTop();
                    reordenarClasificacion();
                    return;
                }
                nodo = nodo.getSiguiente();
            }
        }
    }

    /**
     * Cada vez q se agrege un piloto, nuevo tiempoTop de algun piloto, este
     * actualizara la cola
     */
    public void reordenarClasificacion() {
        if (!clasificacion.Vacia()) {
            FCola aux = new FCola();

            while (!clasificacion.Vacia()) {
                Participante p = buscarMenorTiempo();
                aux.Encolar(p);
                clasificacion.Eliminar_Intermedio_Cola(p);
            }
            while (!aux.Vacia()) {
                clasificacion.Encolar((Participante) aux.getPrimero().getDato());
                aux.Desacolar();
            }
        }
    }

    /**
     * Busco un Piloto con el menor tiempo, siemrpe me dara el q sea mayor a 0 o
     * si no el de 0
     *
     * @return Un Piloto
     */
    public Participante buscarMenorTiempo() {
        if (!clasificacion.Vacia()) {
            FNodo nodo = getClasificacion().getPrimero();
            Participante pMenor = (Participante) nodo.getDato();

            while (nodo != null) {
                Participante p = (Participante) nodo.getDato();
                if (pMenor.getTiempoTop() == 0 && p.getTiempoTop() > 0) {
                    pMenor = p;
                } else if (p.getTiempoTop() > 0 && p.getTiempoTop() < pMenor.getTiempoTop()) {
                    pMenor = p;
                }
                nodo = nodo.getSiguiente();
            }

            return pMenor;
        }

        return null;

    }

    /**
     * Muevo los clasificados a la siguiente ronda
     *
     * @param destino Ronda siguiente
     * @param clasificados Numero que pasan a la siguiente Ronda
     */
    public void moverRondaSig(Ronda destino, int clasificados) {
        if (!clasificacion.Vacia()) {
            for (int i = 0; i < clasificados && !clasificacion.Vacia(); i++) {
                FNodo nodo = clasificacion.getPrimero();
                Participante p = (Participante) nodo.getDato();

                destino.getClasificacion().Encolar(p);
                clasificacion.Desacolar();
            }
        }

    }

    public Participante buscarParticipante(String nombre) {
        if (clasificacion == null) {
            return null;
        }

        FNodo actual = clasificacion.getPrimero();
        while (actual != null) {
            Object dato = actual.getDato();
            if (dato instanceof Participante) {
                Participante part = (Participante) dato;
                if (part.getPiloto().getNombre().equalsIgnoreCase(nombre)) {
                    return part;
                }
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

}
