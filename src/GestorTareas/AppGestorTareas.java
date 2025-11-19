/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorTareas;

/**
 *
 * @author Cele
 */
public class AppGestorTareas {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            GestorTareasVista vista = new GestorTareasVista();
            GestorTareasControlador controlador = new GestorTareasControlador(vista);
            vista.setVisible(true);
        });
    }
}
