/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorTareas;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
/**
 *
 * @author Cele
 */
public class GestorTareasControlador {
    
     private GestorTareasVista vista;
    
    public GestorTareasControlador(GestorTareasVista vista) {
        this.vista = vista;
        iniciarEventos();
    }
    
    private void iniciarEventos() {
        vista.getBtnAgregar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarTarea();
            }
        });
        
        vista.getBtnMarcarCompletada().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                marcarCompletada();
            }
        });
    }
    
    private void agregarTarea() {
        String nombre = vista.getTxtNombreTarea().getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                    "Ingrese un nombre de tarea.",
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        GestorTareas tarea = new GestorTareas(nombre);
        vista.getModeloLista().addElement(tarea);
        vista.getTxtNombreTarea().setText("");
    }
    
    private void marcarCompletada() {
        int indice = vista.getLstTareas().getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(vista, 
                    "Seleccione una tarea de la lista.",
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DefaultListModel modelo = vista.getModeloLista();
        GestorTareas tarea = (GestorTareas) modelo.getElementAt(indice);
        tarea.setCompletada(true);
        modelo.setElementAt(tarea, indice);
    }
}
