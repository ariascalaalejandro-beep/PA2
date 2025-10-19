/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;


/**
 *
 * @author Drakyc AlarkaSG
 */
public class Recompensa {
    private String nombre;
    private String descripcion;

    public Recompensa(String nombre, String descripcion) {
        this.nombre = nombre; this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return nombre + " (" + descripcion + ")";
    }
}
