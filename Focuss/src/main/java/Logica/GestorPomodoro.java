/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.TemporizadorPomodoro;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorPomodoro {
    private TemporizadorPomodoro temporizador;

    public GestorPomodoro() { temporizador = new TemporizadorPomodoro(25, 5); }

    public void iniciar() { temporizador.iniciar(); }
    public void pausar() { temporizador.pausar(); }
    public void detener() { temporizador.detener(); }
    public boolean estaCorriendo() { return temporizador.estaCorriendo(); }
    public boolean estaPausado() { return temporizador.estaPausado(); }
}
