/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Materia;
import Dominio.Subtema;
import Dominio.Pregunta;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorMaterias {
    private List<Materia> materias;

    public GestorMaterias() {
        materias = new ArrayList<>();
        inicializarPorDefecto();
    }

    private void inicializarPorDefecto() {
        Materia m1 = new Materia(UUID.randomUUID().toString(), "Matemáticas");
        Subtema s1 = new Subtema(UUID.randomUUID().toString(), "Álgebra - Ecuaciones");
        s1.agregarPregunta(new Pregunta("¿Cuál es la solución de x+3=7?", List.of("2","4","-4","10"), 1));
        s1.agregarPregunta(new Pregunta("¿x^2=9 => x = ?", List.of("3","-3","±3","0"), 2));
        m1.agregarSubtema(s1);

        Subtema s2 = new Subtema(UUID.randomUUID().toString(), "Geometría - Ángulos");
        s2.agregarPregunta(new Pregunta("Suma de ángulos internos triángulo:", List.of("180","360","90","270"), 0));
        m1.agregarSubtema(s2);

        Materia m2 = new Materia(UUID.randomUUID().toString(), "Física");
        Subtema f1 = new Subtema(UUID.randomUUID().toString(), "Cinemática - Velocidad");
        f1.agregarPregunta(new Pregunta("v = d / t. Si d=10 m, t=2 s, v=?", List.of("5 m/s","2 m/s","20 m/s","0.2 m/s"), 0));
        m2.agregarSubtema(f1);

        materias.add(m1); materias.add(m2);
    }

    public List<Materia> getMateriasDisponibles() { return materias; }
    public Materia buscarPorIndice(int idx) {
        if (idx < 0 || idx >= materias.size()) return null;
        return materias.get(idx);
    }
}