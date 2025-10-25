package Estructura_De_Datos;

public class FLista_Doble {

    private FNodo_Do primero;
    private FNodo_Do ultimo;
    private int tamanio;

    public FLista_Doble(FNodo_Do primero, FNodo_Do ultimo, int tamanio) {
        this.primero = primero;
        this.ultimo = ultimo;
        this.tamanio = tamanio;
    }

    public FLista_Doble() {
        this.primero = null;
        this.ultimo = null;
        this.tamanio = 0;
    }

    public FNodo_Do getPrimero() {
        return primero;
    }

    public void setPrimero(FNodo_Do primero) {
        this.primero = primero;
    }

    public FNodo_Do getUltimo() {
        return ultimo;
    }

    public void setUltimo(FNodo_Do ultimo) {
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
        return "Lista_Doble{" + "primero=" + primero + ", ultimo=" + ultimo + ", tamanio=" + tamanio + '}';
    }

    public boolean Vacia() {
        return primero == null && ultimo == null && tamanio == 0;
    }

    public void Ingresar_Primero(Object dato) {
        if (Vacia()) {
            primero = ultimo = new FNodo_Do(dato);
        } else {
            FNodo_Do nuevo = new FNodo_Do(dato, primero, null);
            primero.setAnterior(nuevo);
            primero = nuevo;
        }
        tamanio++;
    }

    public void Ingresar_Ultimo(Object dato) {
        if (Vacia()) {
            primero = ultimo = new FNodo_Do(dato);
        } else {
            FNodo_Do nuevo = new FNodo_Do(dato, null, ultimo);
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }
        tamanio++;
    }

    public void Eliminar_Primero() {
        if (!Vacia()) {
            if (primero == ultimo) {
                primero = ultimo = null;
            } else {
                primero = primero.getSiguiente();
                primero.setAnterior(null);
            }
            tamanio--;
        }
    }

    public void Eliminar_Ultimo() {
        if (!Vacia()) {
            if (primero == ultimo) {
                primero = ultimo = null;

            } else {
                ultimo = ultimo.getAnterior();
                ultimo.setSiguiente(null);
            }
            tamanio--;
        }

    }

    public FNodo_Do Eliminar_Intermedio_Lista(Object x) {
        FNodo_Do eliminado = null;
        if (!Vacia()) {
            if (primero.getDato() == x) {
                if (primero == ultimo) {
                    eliminado = primero;
                    primero = ultimo = null;
                } else {
                    eliminado = primero;
                    primero = primero.getSiguiente();
                    primero.setAnterior(null);
                }
                tamanio--;
                return eliminado;
            } else {
                FNodo_Do actual = primero.getSiguiente();
                FNodo_Do anterior = primero;

                while (actual != null && actual.getDato() != x) {
                    anterior = actual;
                    actual = actual.getSiguiente();
                }
                if (actual == null) {
                    return null;
                }
                eliminado = actual;
                if (actual == ultimo) {
                    ultimo = anterior;
                    ultimo.setSiguiente(null);
                } else {

                    anterior.setSiguiente(actual.getSiguiente());
                    actual.getSiguiente().setAnterior(anterior);
                }
                tamanio--;
            }
        }

        return eliminado;

    }

    public String Mostrar_Lista() {
        String lista = "Vacía";
        if (!Vacia()) {
            lista = "";
            FNodo_Do aux = ultimo;
            while (aux != null) {
                lista = aux.getDato() + " \n" + lista;
                aux = aux.getAnterior();
            }
        }
        return lista;
    }
}
