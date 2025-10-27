/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Materia;
import Dominio.Materia;
import Dominio.Pregunta;
import Dominio.Pregunta;
import Dominio.Subtema;
import Dominio.Subtema;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorMaterias {

    private final List<Materia> materias = new ArrayList<>();

    public GestorMaterias() {
        inicializarMaterias();
    }

    public List<Materia> getMateriasDisponibles() {
        return materias;
    }

    private void inicializarMaterias() {
        materias.clear();

        // 1) Matemáticas
        Materia mat = new Materia("Matemáticas");
        Subtema algebra = new Subtema("Álgebra");
        Subtema geometria = new Subtema("Geometría");
        generarPreguntasAlgebra(algebra, 50);
        generarPreguntasGeometria(geometria, 50);
        mat.agregarSubtema(algebra);
        mat.agregarSubtema(geometria);
        materias.add(mat);

        // 2) Programación
        Materia prog = new Materia("Programación");
        Subtema fundProg = new Subtema("Fundamentos de programación");
        Subtema estructuras = new Subtema("Estructuras de datos");
        generarPreguntasProgramacionFund(fundProg, 50);
        generarPreguntasEstructuras(estructuras, 50);
        prog.agregarSubtema(fundProg);
        prog.agregarSubtema(estructuras);
        materias.add(prog);

        // 3) Historia
        Materia his = new Materia("Historia");
        Subtema revFr = new Subtema("Revolución Francesa");
        Subtema ww2 = new Subtema("Segunda Guerra Mundial");
        generarPreguntasRevolucionFrancesa(revFr, 50);
        generarPreguntasWW2(ww2, 50);
        his.agregarSubtema(revFr);
        his.agregarSubtema(ww2);
        materias.add(his);

        // 4) Química
        Materia qui = new Materia("Química");
        Subtema enlaces = new Subtema("Enlaces químicos");
        Subtema reacciones = new Subtema("Reacciones químicas");
        generarPreguntasEnlaces(enlaces, 50);
        generarPreguntasReacciones(reacciones, 50);
        qui.agregarSubtema(enlaces);
        qui.agregarSubtema(reacciones);
        materias.add(qui);

        // 5) Física
        Materia fis = new Materia("Física");
        Subtema movimiento = new Subtema("Movimiento");
        Subtema energia = new Subtema("Energía");
        generarPreguntasMovimiento(movimiento, 50);
        generarPreguntasEnergia(energia, 50);
        fis.agregarSubtema(movimiento);
        fis.agregarSubtema(energia);
        materias.add(fis);

        // 6) Biología
        Materia bio = new Materia("Biología");
        Subtema celula = new Subtema("Célula");
        Subtema genetica = new Subtema("Genética");
        generarPreguntasCelula(celula, 50);
        generarPreguntasGenetica(genetica, 50);
        bio.agregarSubtema(celula);
        bio.agregarSubtema(genetica);
        materias.add(bio);

        // 7) Inglés
        Materia ing = new Materia("Inglés");
        Subtema gram = new Subtema("Gramática");
        Subtema vocab = new Subtema("Vocabulario");
        generarPreguntasInglesGram(gram, 50);
        generarPreguntasInglesVocab(vocab, 50);
        ing.agregarSubtema(gram);
        ing.agregarSubtema(vocab);
        materias.add(ing);

        // 8) Geografía
        Materia geo = new Materia("Geografía");
        Subtema continentes = new Subtema("Continentes");
        Subtema climas = new Subtema("Climas");
        generarPreguntasContinentes(continentes, 50);
        generarPreguntasClimas(climas, 50);
        geo.agregarSubtema(continentes);
        geo.agregarSubtema(climas);
        materias.add(geo);

        // 9) Arte
        Materia art = new Materia("Arte");
        Subtema pintura = new Subtema("Pintura");
        Subtema musica = new Subtema("Música");
        generarPreguntasPintura(pintura, 50);
        generarPreguntasMusica(musica, 50);
        art.agregarSubtema(pintura);
        art.agregarSubtema(musica);
        materias.add(art);

        // 10) Tecnología
        Materia tec = new Materia("Tecnología");
        Subtema internet = new Subtema("Internet");
        Subtema ia = new Subtema("Inteligencia Artificial");
        generarPreguntasInternet(internet, 50);
        generarPreguntasIA(ia, 50);
        tec.agregarSubtema(internet);
        tec.agregarSubtema(ia);
        materias.add(tec);
    }


    private void generarPreguntasAlgebra(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Resuelve: 2x + 3 = " + (5 + i) + " . ¿Cuál es x? (ejemplo " + i + ")";
            List<String> ops = List.of(
                    "x = " + ( (5 + i - 3) / 2 ),
                    "x = " + ( (5 + i - 1) / 2 ),
                    "x = " + ( (5 + i - 5) / 2 ),
                    "Ninguna de las anteriores"
            );
            int correcto = 0;
            s.agregarPregunta(new Pregunta(enu, ops, correcto));
        }
    }

    private void generarPreguntasGeometria(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Cuántos grados suman los ángulos internos de un polígono de " + (i+2) + " lados?";
            int suma = (i+2 - 2) * 180;
            List<String> ops = List.of(
                    String.valueOf(suma),
                    String.valueOf(suma + 90),
                    String.valueOf(suma - 90),
                    "No aplica"
            );
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasProgramacionFund(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué instrucción se usa para repetir un bloque n veces en muchos lenguajes?";
            List<String> ops = List.of("if", "for/while", "switch", "return");
            s.agregarPregunta(new Pregunta(enu + " (ejemplo " + i + ")", ops, 1));
        }
    }

    private void generarPreguntasEstructuras(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué estructura LIFO se utiliza para almacenar elementos temporalmente? (ej " + i + ")";
            List<String> ops = List.of("Cola (Queue)", "Pila (Stack)", "Lista enlazada", "Árbol");
            s.agregarPregunta(new Pregunta(enu, ops, 1));
        }
    }

    private void generarPreguntasRevolucionFrancesa(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿En qué año comenzó la Revolución Francesa? (versión " + i + ")";
            List<String> ops = List.of("1789", "1776", "1804", "1799");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasWW2(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿En qué año terminó la Segunda Guerra Mundial? (ej " + i + ")";
            List<String> ops = List.of("1945", "1939", "1950", "1940");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasEnlaces(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué tipo de enlace se forma entre un metal y un no metal? (ej " + i + ")";
            List<String> ops = List.of("Iónico", "Covalente", "Metálico", "Híbrido");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasReacciones(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué ley conserva la masa en una reacción química? (ej " + i + ")";
            List<String> ops = List.of("Ley de conservación de la masa", "Ley de Avogadro", "Ley de Faraday", "Ley de Hess");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasMovimiento(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Si un objeto se mueve a velocidad constante, ¿su aceleración es? (ej " + i + ")";
            List<String> ops = List.of("Cero", "Constante distinta de cero", "Variable", "No definida");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasEnergia(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Unidad SI de la energía (ej " + i + "):";
            List<String> ops = List.of("Julio (J)", "Newton (N)", "Watt (W)", "Culombio (C)");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasCelula(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Cuál es la unidad básica de la vida? (ej " + i + ")";
            List<String> ops = List.of("Célula", "Tejido", "Órgano", "Sistemas");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasGenetica(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Quién formuló las leyes de la herencia? (ej " + i + ")";
            List<String> ops = List.of("Mendel", "Darwin", "Watson", "Crick");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasInglesGram(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Complete: She ___ to school every day. (ej " + i + ")";
            List<String> ops = List.of("go", "goes", "gone", "going");
            s.agregarPregunta(new Pregunta(enu, ops, 1));
        }
    }

    private void generarPreguntasInglesVocab(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Translate: 'House' (ej " + i + ")";
            List<String> ops = List.of("Casa", "Perro", "Coche", "Árbol");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasContinentes(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Cuántos continentes hay en la Tierra? (ej " + i + ")";
            List<String> ops = List.of("7", "6", "5", "8");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasClimas(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Tipo climático caracterizado por lluvias intensas y vegetación densa (ej " + i + ")";
            List<String> ops = List.of("Tropical", "Ártico", "Desértico", "Templado");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasPintura(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Quién pintó la Mona Lisa? (ej " + i + ")";
            List<String> ops = List.of("Leonardo da Vinci", "Van Gogh", "Picasso", "Rembrandt");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasMusica(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "Beethoven es conocido como compositor de: (ej " + i + ")";
            List<String> ops = List.of("Música clásica", "Jazz", "Rock", "Pop");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasInternet(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué significa WWW? (ej " + i + ")";
            List<String> ops = List.of("World Wide Web", "Wireless Web World", "Wide World Web", "Web World Wide");
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }

    private void generarPreguntasIA(Subtema s, int cantidad) {
        for (int i = 1; i <= cantidad; i++) {
            String enu = "¿Qué es aprendizaje supervisado en IA? (ej " + i + ")";
            List<String> ops = List.of(
                    "Modelo aprende con datos etiquetados",
                    "Modelo se crea sin datos",
                    "Modelo que solo predice números",
                    "Ninguna de las anteriores"
            );
            s.agregarPregunta(new Pregunta(enu, ops, 0));
        }
    }
}