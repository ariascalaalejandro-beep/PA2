/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Drakyc AlarkaSG
 */

public class Pregunta {
    private String enunciado;
    private List<String> opciones;
    private int correcta; // índice 0-based de la opción correcta

    public Pregunta(String enunciado, List<String> opciones, int correcta) {
        this.enunciado = enunciado;
        this.opciones = new ArrayList<>(opciones);
        this.correcta = correcta;
    }

    // Getters / Setters
    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public List<String> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<String> opciones) {
        this.opciones = new ArrayList<>(opciones);
    }

    public int getCorrecta() {
        return correcta;
    }

    public void setCorrecta(int correcta) {
        this.correcta = correcta;
    }

    // ---------- Métodos esperados por tu código ----------

    /**
     * Valida si la respuesta (índice 0-based) es correcta.
     * Nombre requerido: validarRespuesta(int)
     */
    public boolean validarRespuesta(int seleccionIndexZeroBased) {
        return seleccionIndexZeroBased == correcta;
    }

    /**
     * Devuelve la respuesta correcta como texto (ej. "Opción X").
     * Nombre requerido: getRespuestaCorrecta()
     */
    public String getRespuestaCorrecta() {
        if (opciones == null || opciones.isEmpty()) return "";
        if (correcta < 0 || correcta >= opciones.size()) return "";
        return opciones.get(correcta);
    }

    // Alias útiles (por si otras partes usan distinto nombre)
    public boolean esCorrecta(int seleccionIndexZeroBased) {
        return validarRespuesta(seleccionIndexZeroBased);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(enunciado).append("\n");
        for (int i = 0; i < opciones.size(); i++) {
            sb.append("  ").append(i + 1).append(") ").append(opciones.get(i)).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pregunta)) return false;
        Pregunta pregunta = (Pregunta) o;
        return Objects.equals(enunciado, pregunta.enunciado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enunciado);
    }
}