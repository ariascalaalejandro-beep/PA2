/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Cuestionario {
    private List<Pregunta> preguntas;
    

    public Cuestionario(List<Pregunta> preguntas) {
        this.preguntas = preguntas;
    }

    public int realizar(Scanner sc) {
        int aciertos = 0;
        for (Pregunta p : preguntas) {
            System.out.println("\n❓ " + p.getEnunciado());
            List<String> opciones = p.getOpciones();
            for (int i = 0; i < opciones.size(); i++) {
                System.out.println((i + 1) + ") " + opciones.get(i));
            }
            System.out.print("Tu respuesta: ");
            String resp = sc.nextLine().trim();
            try {
                int seleccion = Integer.parseInt(resp) - 1;
                if (p.validarRespuesta(seleccion)) {
                    aciertos++;
                    System.out.println("Correcto!");
                } else {
                    System.out.println("Incorrecto. La respuesta era: " + p.getRespuestaCorrecta());
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Opción inválida.");
            }
        }
        System.out.println("\nResultado: " + aciertos + "/" + preguntas.size());
        return aciertos;
    }
}