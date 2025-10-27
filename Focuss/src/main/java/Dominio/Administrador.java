/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.List;   
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Administrador extends Usuario {

    public Administrador(String nombre, String email, String password) {
        super(nombre, email, password);
    }

    // Agregar una pregunta
    public void agregarPregunta(Subtema subtema, Pregunta pregunta) {
        if (subtema != null && pregunta != null) {
            subtema.agregarPregunta(pregunta);
            System.out.println("✅ Pregunta agregada correctamente al subtema: " + subtema.getTitulo());
        }
    }

    // Eliminar pregunta
    public void eliminarPregunta(Subtema subtema, int indice) {
    if (subtema == null || subtema.getPreguntas().isEmpty()) {
        System.out.println("⚠️ No hay preguntas en este subtema.");
        return;
    }
    if (indice < 0 || indice >= subtema.getPreguntas().size()) {
        System.out.println("⚠️ Índice inválido.");
        return;
    }
    Pregunta eliminada = subtema.getPreguntas().remove(indice);
    System.out.println("🗑️ Pregunta eliminada: " + eliminada.getEnunciado());
}

    // Mostrar preguntas
    public void mostrarPreguntas(Subtema subtema) {
        System.out.println("\n📘 Preguntas en: " + subtema.getTitulo());
        List<Pregunta> lista = subtema.getPreguntas();
        if (lista.isEmpty()) {
            System.out.println("⚠️ No hay preguntas en este subtema.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ") " + lista.get(i).getEnunciado());
        }
    }

    // Editar pregunta
    public void editarPregunta(Subtema subtema, int indice, String nuevoTexto) {
        List<Pregunta> lista = subtema.getPreguntas();
        if (indice >= 0 && indice < lista.size()) {
            lista.get(indice).setEnunciado(nuevoTexto);
            System.out.println("✏️ Pregunta actualizada correctamente.");
        } else {
            System.out.println("⚠️ Índice inválido.");
        }
    }
}