package Estructura_De_Datos;

public class FNodo{

    private Object dato;
    private FNodo siguiente;

//Constructor - Insertar por la primera posición
    public FNodo(Object dato, FNodo siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

//Constructor - Insertar por la ultima posición
    public FNodo(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }

//Constructor - Crear un objeto vacio
    public FNodo() {
        this.dato = 0;
        this.siguiente = null;
    }

    public Object getDato() {
        return dato;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public FNodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(FNodo siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato + ", siguiente=" + siguiente + '}';
    }

}
