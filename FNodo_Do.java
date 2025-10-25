package Estructura_De_Datos;

public class FNodo_Do {
private Object dato;
    private FNodo_Do siguiente;
    private FNodo_Do anterior;

    //Constructor - Insertar por la primero posición
    public FNodo_Do(Object dato, FNodo_Do siguiente, FNodo_Do anterior) {
        this.dato = dato;
        this.siguiente = siguiente;
        this.anterior = anterior;
    }

    public FNodo_Do(Object dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }

    //Constructor - Insertar por la ultima posición
    public FNodo_Do(Object dato, FNodo_Do anterior) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = anterior;
    }

    //Constructor - Crear un objeto vacio
    public FNodo_Do() {
        this.dato = 0;
        this.siguiente = null;
        this.anterior = null;
    }

    public Object getDato() {
        return dato;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public FNodo_Do getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(FNodo_Do siguiente) {
        this.siguiente = siguiente;
    }

    public FNodo_Do getAnterior() {
        return anterior;
    }

    public void setAnterior(FNodo_Do anterior) {
        this.anterior = anterior;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato + ", siguiente=" + siguiente + ", anterior=" + anterior + '}';
    }
}
