/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Drakyc AlarkaSG
 */


public class Articulo {
    private String nombre;
    private String descripcion;
    private int precio;

    public Articulo(String nombre, String descripcion, int precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getPrecio() { return precio; }

    @Override
    public String toString() {
        return nombre + " - " + descripcion + " (" + precio + " monedas)";
    }
}
