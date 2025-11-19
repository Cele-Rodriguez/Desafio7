/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conversor;

/**
 *
 * @author Cele
 */
public class AppConversor {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            Conversor modelo = new Conversor();
            ConversorVista vista = new ConversorVista();
            ConversorControlador controlador = new ConversorControlador(modelo, vista);
            vista.setVisible(true);
        });
    }
}
