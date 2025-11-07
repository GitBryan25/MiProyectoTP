package Administrador;

import ProyectoFinalAlgoritmos.*;

public class Inventario_Adm{
void main() {
    ListaMercaderia listaCompartida = new ListaMercaderia();
    listaCompartida.cargarDesdeArchivo(); // 🔹 carga lo que ya estaba guardado
    java.awt.EventQueue.invokeLater(() -> new AgregarMercaderia(listaCompartida).setVisible(true));
}
}

