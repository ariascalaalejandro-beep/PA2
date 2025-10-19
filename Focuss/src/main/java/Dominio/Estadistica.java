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
    private int pomodorosCompletos;
    private int tareasCompletadas;
    private int monedas;

    public Estadistica() { this.pomodorosCompletos = 0; this.tareasCompletadas = 0; this.monedas = 0; }

    public void sumarPomodoro() { pomodorosCompletos++; }
    public void sumarTarea() { tareasCompletadas++; }
    public void sumarMonedas(int m) { monedas += m; if (monedas < 0) monedas = 0; }

    public int getMonedas() { return monedas; }

    @Override
    public String toString() {
        return "Pomodoros: " + pomodorosCompletos + " | Tareas: " + tareasCompletadas + " | Monedas: " + monedas;
    }
}