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
public class Subtema {
    private String id;
    private String titulo;
    private List<Pregunta> preguntas;

    public Subtema(String id, String titulo) {
        this.id = id; this.titulo = titulo; this.preguntas = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public List<Pregunta> getPreguntas() { return preguntas; }
    public void agregarPregunta(Pregunta p) { preguntas.add(p); }

    @Override
    public String toString() { return titulo; }
}

