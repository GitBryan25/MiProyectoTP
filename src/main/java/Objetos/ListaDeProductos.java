package Objetos;

public class ListaDeProductos {
    private NodoProducto cabeza;

    public void agregarProducto(Productos p) {
        NodoProducto nuevo = new NodoProducto(p);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoProducto aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }
    
public String mostrarProductos() {
    if (cabeza == null) {
        return "No hay productos registrados.";
    }

    String texto = "";
    NodoProducto aux = cabeza;
    while (aux != null) {
        texto = texto + aux.dato.toString() + "\n";
        aux = aux.siguiente;
    }
    return texto;
}
}