/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Drakyc AlarkaSG
 */
public class TemporizadorPomodoro implements ITemporizable, Runnable {
    private final int trabajoMin;
    private final int descansoMin;
    private int segundosRestantes;
    private volatile boolean corriendo;
    private volatile boolean pausado;
    private volatile String estado;
    private Thread hilo;

    public TemporizadorPomodoro(int trabajoMin, int descansoMin) {
        this.trabajoMin = trabajoMin; this.descansoMin = descansoMin; this.estado = "DETENIDO";
    }

    @Override
    public void iniciar() {
        if (corriendo) { System.out.println("Pomodoro ya en ejecución."); return; }
        estado = "TRABAJANDO"; segundosRestantes = trabajoMin * 60; corriendo = true; pausado = false;
        hilo = new Thread(this); hilo.start();
    }

    @Override
    public void pausar() {
        if (!corriendo) { System.out.println("No hay pomodoro en ejecución."); return; }
        pausado = !pausado; System.out.println(pausado ? "Pausado." : "Reanudado.");
    }

    @Override
    public void detener() {
        corriendo = false; pausado = false; estado = "DETENIDO"; System.out.println("Pomodoro detenido.");
    }

    @Override public void reiniciar() { detener(); iniciar(); }
    @Override public boolean estaCorriendo() { return corriendo; }
    @Override public boolean estaPausado() { return pausado; }

    @Override
    public void run() {
        try {
            while (corriendo) {
                if (!pausado) {
                    mostrar();
                    Thread.sleep(1000);
                    segundosRestantes--;
                    if (segundosRestantes <= 0) {
                        if ("TRABAJANDO".equals(estado)) {
                            System.out.println("\n🏁 Fin trabajo. Comienza descanso.");
                            estado = "DESCANSO"; segundosRestantes = descansoMin * 60;
                        } else {
                            System.out.println("\n✅ Fin ciclo (descanso terminado).");
                            corriendo = false;
                            break;
                        }
                    }
                } else Thread.sleep(1000);
            }
        } catch (InterruptedException ex) {
            System.out.println("Temporizador interrumpido."); corriendo = false;
        }
    }

    private void mostrar() {
        int m = segundosRestantes / 60; int s = segundosRestantes % 60;
        System.out.printf("\r[%s] %02d:%02d  ", estado, m, s); System.out.flush();
    }
}