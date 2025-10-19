/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Pregunta;
import Dominio.Subtema;
import Dominio.Pregunta;
import Dominio.Subtema;
import Dominio.Cuestionario;
import java.util.*;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorCuestionarios {

    public static final int MONEDAS_POR_ACIERTO = 10;

    // 🔸 Guarda por ID de subtema las preguntas ya usadas
    private final Map<String, Set<Pregunta>> preguntasUsadas = new HashMap<>();

    /**
     * Lanza un cuestionario aleatorio del subtema, evitando repeticiones.
     */
    public int lanzarYCalificar(Subtema subtema, Scanner sc) {
        List<Pregunta> disponibles = new ArrayList<>(subtema.getPreguntas());
        if (disponibles.isEmpty()) {
            System.out.println("⚠️ Este subtema aún no tiene preguntas registradas.");
            return 0;
        }

        // Obtener las preguntas ya usadas para este subtema
        Set<Pregunta> usadas = preguntasUsadas.computeIfAbsent(subtema.getId(), k -> new HashSet<>());

        // Filtrar las no usadas
        List<Pregunta> noUsadas = new ArrayList<>();
        for (Pregunta p : disponibles) {
            if (!usadas.contains(p)) {
                noUsadas.add(p);
            }
        }

        // Si ya se usaron todas, reiniciar el banco de este subtema
        if (noUsadas.isEmpty()) {
            System.out.println("\n🔄 Has respondido todas las preguntas del subtema \"" + subtema.getTitulo() + "\".");
            System.out.println("Se reinicia el banco de este subtema para nuevas preguntas.");
            usadas.clear();
            noUsadas.addAll(disponibles);
        }

        // Mezclar aleatoriamente las preguntas no usadas
        Collections.shuffle(noUsadas);

        // Tomar máximo 3 preguntas distintas
        int n = Math.min(3, noUsadas.size());
        List<Pregunta> elegidas = noUsadas.subList(0, n);

        // Registrar las preguntas como usadas
        usadas.addAll(elegidas);

        // Crear y ejecutar el cuestionario
        System.out.println("\nCuestionario del subtema: " + subtema.getTitulo());
        Cuestionario c = new Cuestionario(elegidas);
        return c.ejecutarYCalificar(sc);
    }
}