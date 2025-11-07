package Administrador;

public class NodoMercaderia {
    Mercaderia dato;
    NodoMercaderia siguiente;

    public NodoMercaderia(Mercaderia dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Mercaderia getDato() {
        return dato;
    }

    public void setDato(Mercaderia dato) {
        this.dato = dato;
    }

    public NodoMercaderia getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoMercaderia siguiente) {
        this.siguiente = siguiente;
    }
    
    
}
