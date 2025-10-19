/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Cuestionario {
    private List<Pregunta> preguntas;

    public Cuestionario(List<Pregunta> preguntas) { this.preguntas = preguntas; }

    public static Cuestionario crearAleatorio(Subtema s, int n) {
        List<Pregunta> lista = s.getPreguntas();
        if (lista.isEmpty()) return new Cuestionario(lista);
        if (lista.size() <= n) return new Cuestionario(lista);
        Random r = new Random();
        List<Pregunta> elegidas = r.ints(0, lista.size()).distinct().limit(n)
                .mapToObj(lista::get).collect(Collectors.toList());
        return new Cuestionario(elegidas);
    }

    public int ejecutarYCalificar(java.util.Scanner sc) {
        if (preguntas == null || preguntas.isEmpty()) {
            System.out.println("No hay preguntas para este subtema.");
            return 0;
        }
        int aciertos = 0;
        int i = 1;
        for (Pregunta p : preguntas) {
            p.mostrar(i++);
            System.out.print("Respuesta (numero): ");
            int r;
            try { r = Integer.parseInt(sc.nextLine()) - 1; } catch (Exception ex) { r = -1; }
            if (p.esCorrecta(r)) { System.out.println("✔️ Correcto!"); aciertos++; }
            else System.out.println("✖️ Incorrecto.");
        }
        return aciertos;
    }
}