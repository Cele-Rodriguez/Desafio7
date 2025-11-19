/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conversor;

/**
 *
 * @author Cele
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;


public class ConversorControlador {
    private Conversor modelo;
    private ConversorVista vista;
    
    public ConversorControlador(Conversor modelo, ConversorVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        iniciarEventos();
    }
    
    private void iniciarEventos() {
        vista.getBtnConvertir().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertir();
            }
        });
    }
    
    private void convertir() {
        try {
            double valor = Double.parseDouble(vista.getTxtValor().getText());
            String tipo = (String) vista.getCboTipo().getSelectedItem();
            double resultado;
            
            if ("Celsius a Fahrenheit".equals(tipo)) {
                resultado = modelo.celsiusAFahrenheit(valor);
            } else {
                resultado = modelo.fahrenheitACelsius(valor);
            }
            
            vista.getTxtResultado().setText(String.format("%.2f", resultado));
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, 
                    "Ingrese un número válido",
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
