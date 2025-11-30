/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.io.Serializable;

/**
 *
 * @author Drakyc AlarkaSG
 */
public class Estadistica {
    private int clasesTomadas;
    private int monedas;

    public Estadistica() {
        this.clasesTomadas = 0;
        this.monedas = 0;
    }

    public void sumarClase() { clasesTomadas++; }
    public void sumarMonedas(int cantidad) { monedas += cantidad; }

    public int getClasesTomadas() { return clasesTomadas; }
    public int getMonedas() { return monedas; }

    @Override
    public String toString() {
        return "Clases tomadas: " + clasesTomadas + " | Monedas: " + monedas;
    }
    
    public void restarMonedas(int cantidad) {
    if (cantidad > 0 && monedas >= cantidad) {
        monedas -= cantidad;
    } else {
        System.out.println("⚠️ No tienes suficientes monedas.");
    }
}
}