package Estructura_De_Datos;

public class FPila {

    private FNodo cima;
    private int tamanio;

    public FPila() {
        this.cima = null;
        this.tamanio = 0;
    }

    public FPila(FNodo cima, int tamanio) {
        this.cima = cima;
        this.tamanio = tamanio;
    }

    public FNodo getCima() {
        return cima;
    }

    public void setCima(FNodo cima) {
        this.cima = cima;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    @Override
    public String toString() {
        return "Pila{" + "cima=" + cima + ", tamanio=" + tamanio + '}';
    }

    public boolean Vacia() {
        return cima == null && tamanio == 0;
    }

    public void Apilar(Object dato) {
        FNodo nuevo = new FNodo(dato, cima);
        cima = nuevo;
        tamanio++;

    }

    public void Desapilar() {
        if (!Vacia()) {
            cima = cima.getSiguiente();
            tamanio--;
        }
    }

    public String MostrarPila() {
        String pila = "Pila Vacias";
        if (!Vacia()) {
            pila = "";
            FNodo aux = cima;
            while (aux != null) {
                pila += aux.getDato() + " \n";
                aux = aux.getSiguiente();
            }

        }
        return pila;
    }

    public FPila Invertir_Pila() {
        FPila pilaAux = new FPila();

        if (!Vacia()) {
            while (!Vacia()) {
                pilaAux.Apilar(cima.getDato());
                Desapilar();
            }
        }

        return pilaAux;

    }

}
