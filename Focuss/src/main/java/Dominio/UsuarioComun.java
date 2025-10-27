/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Drakyc AlarkaSG
 */
public class UsuarioComun extends Usuario {

    public UsuarioComun(String nombre, String email, String password) {
        super(nombre, email, password);
    }

    
    public void realizarTarea(String nombreTarea) {
        System.out.println( getNombre() + " está realizando la tarea: " + nombreTarea);
        getEstadistica().sumarClase();
    }

    // Permite responder cuestionarios, devolviendo true si lo completó
    public boolean responderCuestionario(String tema) {
        System.out.println( getNombre() + " está respondiendo el cuestionario del tema: " + tema);
        return true; 
    }

    @Override
    public String toString() {
        return "Usuario común: " + getNombre() + " | Email: " + getEmail();
    }
}