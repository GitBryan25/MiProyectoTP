
package Administrador;
import java.io.*;

public class ListaMercaderia {
    private NodoMercaderia cabeza;

    public void agregar(Mercaderia m) {
        NodoMercaderia nuevo = new NodoMercaderia(m);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoMercaderia aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public String mostrarTodo() {
        if (cabeza == null) return "No hay mercadería registrada.";

        StringBuilder sb = new StringBuilder();
        NodoMercaderia aux = cabeza;
        while (aux != null) {
            sb.append(aux.dato.toString()).append("\n");
            aux = aux.siguiente;
        }
        return sb.toString();
    }
    

private void guardarEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("mercaderia.txt"))) {
            NodoMercaderia aux = cabeza;
            while (aux != null) {
                Mercaderia m = aux.dato;
                pw.println(m.getId() + "," + m.getNombre() + "," + m.getCantidad() + "," + m.getFechaVencimiento());
                aux = aux.siguiente;
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    // 🔹 Método para cargar desde archivo al iniciar
    public void cargarDesdeArchivo() {
        File archivo = new File("mercaderia.txt");
        if (!archivo.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                int cantidad = Integer.parseInt(datos[2]);
                String fecha = datos[3];
                agregar(new Mercaderia(id, nombre, cantidad, fecha));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar archivo: " + e.getMessage());
        }
    }
}