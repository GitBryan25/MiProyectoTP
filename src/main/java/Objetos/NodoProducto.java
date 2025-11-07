package Objetos;

public class NodoProducto {
    Productos dato;
    NodoProducto siguiente;

    public NodoProducto(Productos p) {
        this.dato = p;
        this.siguiente = null;
    }

    public Productos getDato() {
        return dato;
    }

    public void setDato(Productos dato) {
        this.dato = dato;
    }

    public NodoProducto getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoProducto siguiente) {
        this.siguiente = siguiente;
    }
    
}

