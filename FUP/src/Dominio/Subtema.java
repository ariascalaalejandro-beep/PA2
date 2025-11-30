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
    private List<Pregunta> preguntas; 
    private final List<Pregunta> preguntasNoUsadas; 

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

   
    public List<Pregunta> obtenerNNoRepetidas(int n) {
        if (n <= 0) return new ArrayList<>();
       
        if (preguntas.isEmpty()) return new ArrayList<>();

        
        if (preguntasNoUsadas.isEmpty()) {
            preguntasNoUsadas.addAll(preguntas);
        }

        
        Collections.shuffle(preguntasNoUsadas);
        int tomar = Math.min(n, preguntasNoUsadas.size());
        List<Pregunta> salida = new ArrayList<>();
        for (int i = 0; i < tomar; i++) {
           
            salida.add(preguntasNoUsadas.remove(0));
        }
        return salida;
    }
    
    
}

