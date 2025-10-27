/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Subtema {
    private final String titulo;
    private List<Pregunta> preguntas; // banco completo
    private final List<Pregunta> preguntasNoUsadas; // pool temporal para sacar sin repetir

    public Subtema(String titulo) {
        this.titulo = titulo;
        this.preguntas = new ArrayList<>();
        this.preguntasNoUsadas = new ArrayList<>();
    }

    public String getTitulo() { return titulo; }

    public List<Pregunta> getPreguntas() { return preguntas; }

   public void agregarPregunta(Pregunta p) {
    if (preguntas == null) preguntas = new ArrayList<>();
    preguntas.add(p);
}

    /**
     * Devuelve hasta 'n' preguntas aleatorias y no repetidas para este subtema.
     * Si se agotan las preguntasNoUsadas, se recarga (se reinicia el ciclo).
     */
    public List<Pregunta> obtenerNNoRepetidas(int n) {
        if (n <= 0) return new ArrayList<>();
        // si no hay preguntas en el banco completo -> vacío
        if (preguntas.isEmpty()) return new ArrayList<>();

        // Si pool vacío, recargar desde el banco completo (reinicia)
        if (preguntasNoUsadas.isEmpty()) {
            preguntasNoUsadas.addAll(preguntas);
        }

        // Mezclar el pool y tomar hasta n elementos
        Collections.shuffle(preguntasNoUsadas);
        int tomar = Math.min(n, preguntasNoUsadas.size());
        List<Pregunta> salida = new ArrayList<>();
        for (int i = 0; i < tomar; i++) {
            // removemos del pool para no repetir
            salida.add(preguntasNoUsadas.remove(0));
        }
        return salida;
    }
    
    
}

