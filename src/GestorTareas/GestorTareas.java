/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorTareas;

/**
 *
 * @author Cele
 */
public class GestorTareas {
        private String nombre;
    private boolean completada;

    public GestorTareas(String nombre) {
        this.nombre = nombre;
        this.completada = false;
    }
    
    public String getNombre() {
        return nombre;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
    
    @Override
    public String toString() {
        // Lo que se muestra en la JList
        return nombre + (completada ? " (Completada)" : " (Pendiente)");
    }
    
}
