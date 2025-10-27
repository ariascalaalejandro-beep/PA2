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

    public static final int MONEDAS_POR_ACIERTO = 5;

  
    private Map<Subtema, Set<Integer>> preguntasUsadas = new HashMap<>();

    public int lanzarYCalificar(Subtema subtema, Scanner sc) {
        List<Pregunta> preguntas = subtema.getPreguntas();
        if (preguntas.isEmpty()) {
            System.out.println("⚠️ No hay preguntas registradas para este subtema.");
            return 0;
        }

       
        preguntasUsadas.putIfAbsent(subtema, new HashSet<>());
        Set<Integer> usadas = preguntasUsadas.get(subtema);

        
        if (usadas.size() == preguntas.size()) {
            usadas.clear();
        }

        
        List<Pregunta> seleccionadas = new ArrayList<>();
        Random r = new Random();
        while (seleccionadas.size() < 3 && seleccionadas.size() < preguntas.size()) {
            int idx = r.nextInt(preguntas.size());
            if (!usadas.contains(idx)) {
                usadas.add(idx);
                seleccionadas.add(preguntas.get(idx));
            }
        }

        int aciertos = 0;
        for (Pregunta p : seleccionadas) {
            System.out.println("\n📘 " + p.getEnunciado());
            List<String> opciones = p.getOpciones();
            for (int i = 0; i < opciones.size(); i++) {
                System.out.println((i + 1) + ") " + opciones.get(i));
            }
            System.out.print("Tu respuesta: ");
            try {
                int resp = Integer.parseInt(sc.nextLine()) - 1;
                if (resp == p.getCorrecta()) {
                    aciertos++;
                    System.out.println("✅ ¡Correcto!");
                } else {
                    System.out.println("❌ Incorrecto. La respuesta era: " + opciones.get(p.getCorrecta()));
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Entrada no válida. Se considera incorrecta.");
            }
        }

        System.out.println("\nHas acertado " + aciertos + " de " + seleccionadas.size());
        return aciertos;
    }
}