package Estructura_De_Datos;

public class FCola {

    private FNodo primero;
    private FNodo ultimo;
    private int tamanio;

    public FCola(FNodo primero, FNodo ultimo, int tamanio) {
        this.primero = primero;
        this.ultimo = ultimo;
        this.tamanio = tamanio;
    }

    public FCola() {
        this.primero = null;
        this.ultimo = null;
        this.tamanio = 0;
    }

    public FNodo getPrimero() {
        return primero;
    }

    public void setPrimero(FNodo primero) {
        this.primero = primero;
    }

    public FNodo getUltimo() {
        return ultimo;
    }

    public void setUltimo(FNodo ultimo) {
        this.ultimo = ultimo;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    @Override
    public String toString() {
        return "Cola{" + "primero=" + primero + ", Ultimo=" + ultimo + ", tamanio=" + tamanio + '}';
    }

    public boolean Vacia() {
        return primero == null && ultimo == null && tamanio == 0;
    }

    public void Encolar(Object dato) {
        FNodo nuevo = new FNodo(dato);
        if (Vacia()) {
            primero = ultimo = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamanio++;
    }

    public void Desacolar() {
        if (!Vacia()) {
            if (primero == ultimo) {
                primero = ultimo = null;
            } else {
                primero = primero.getSiguiente();
            }
            tamanio--;
        }
    }

    public String Mostrar_Cola() {
        String lista = "Vacia";
        if (!Vacia()) {
            lista = "";
            FNodo aux = primero;
            while (aux != null) {
                lista += aux.getDato() + "\n";
                aux = aux.getSiguiente();
            }
        }
        return lista;
    }

    public FNodo Eliminar_Intermedio_Cola(Object x) {
        FNodo eliminado = null;
        if (!Vacia()) {
            if (primero.getDato() == x) {
                if (primero == ultimo) {
                    eliminado = primero;
                    primero = ultimo = null;
                } else {
                    eliminado = primero;
                    primero = primero.getSiguiente();
                }
                tamanio--;
                return eliminado;
            } else {
                FNodo actual = primero;
                FNodo anterior = null;

                while (actual != null && actual.getDato() != x) {
                    anterior = actual;
                    actual = actual.getSiguiente();
                }
                if (actual == null) {
                    return null;
                }

                eliminado = actual;
                anterior.setSiguiente(actual.getSiguiente());

                if (actual == ultimo) {
                    ultimo = anterior;
                }
                tamanio--;
            }
        }
        return eliminado;
    }

}
