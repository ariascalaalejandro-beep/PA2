/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Materia {
    private final String nombre;
    private final List<Subtema> subtemas;

    public Materia(String nombre) {
        this.nombre = nombre;
        this.subtemas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public List<Subtema> getSubtemas() { return subtemas; }

    public void agregarSubtema(Subtema s) {
        if (s != null) subtemas.add(s);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
