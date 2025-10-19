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
public class Pregunta {
    private String enunciado;
    private List<String> opciones;
    private int indiceCorrecto;

    public Pregunta(String enunciado, List<String> opciones, int indiceCorrecto) {
        this.enunciado = enunciado; this.opciones = opciones; this.indiceCorrecto = indiceCorrecto;
    }

    public boolean esCorrecta(int idx) { return idx == indiceCorrecto; }

    public void mostrar(int numero) {
        System.out.println(numero + ") " + enunciado);
        for (int i = 0; i < opciones.size(); i++)
            System.out.println("   " + (i+1) + ". " + opciones.get(i));
    }
    
  @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Pregunta)) return false;
    Pregunta other = (Pregunta) obj;
    return enunciado.equalsIgnoreCase(other.enunciado);
}

@Override
public int hashCode() {
    return enunciado.toLowerCase().hashCode();
}
}

