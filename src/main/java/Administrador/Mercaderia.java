
package Administrador;


public class Mercaderia {
    private int id;
    private String nombre;
    private int cantidad;
    private String fechaVencimiento;

    public Mercaderia(int id, String nombre, int cantidad, String fechaVencimiento) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public String getFechaVencimiento() { return fechaVencimiento; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre +
               " | Cantidad: " + cantidad +
               " | Vence: " + fechaVencimiento;
    }
}
