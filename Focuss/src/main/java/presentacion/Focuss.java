/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package presentacion;

import Logica.GestorMaterias;
import Dominio.Articulo;
import Dominio.Materia;
import Dominio.Usuario;
import Logica.GestorCuestionarios;
import Logica.GestorMaterias;
import Logica.GestorPomodoro;
import Logica.GestorTienda;
import Logica.GestorUsuarios;
import Dominio.*;
import Logica.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @author Drakyc AlarkaSG
 */
public class Focuss {
    private static GestorUsuarios gestorUsuarios;
    private static GestorMaterias gestorMaterias;
    private static GestorPomodoro gestorPomodoro;
    private static GestorCuestionarios gestorCuestionarios;
    private static GestorTienda gestorTienda;

    private static Usuario usuarioActivo;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
    gestorUsuarios = new GestorUsuarios();
    gestorMaterias = new GestorMaterias();
    gestorPomodoro = new GestorPomodoro();
    gestorCuestionarios = new GestorCuestionarios();
    gestorTienda = new GestorTienda();

    // Crea un admin por defecto para pruebas
    gestorUsuarios.registrar("Admin", "admin@focus.com", "admin123", true);

    while (true) {
        if (usuarioActivo == null) pantallaLogin();
        else if (usuarioActivo instanceof Administrador) menuAdministrador();
        else pantallaPrincipal();
    }
    }

    private static void pantallaLogin() {
        System.out.println("\n=== FOCUS UP ===");
        System.out.println("1) Registrarse");
        System.out.println("2) Iniciar sesión");
        System.out.println("3) Salir");
        System.out.print("Opción: ");
        String op = sc.nextLine();
        switch (op) {
            case "1": registrar(); break;
            case "2": login(); break;
            case "3": System.out.println("Adiós."); System.exit(0); break;
            default: System.out.println("Opción inválida."); break;
        }
    }

  private static void registrar() {
    System.out.print("Nombre: "); String n = sc.nextLine();
    System.out.print("Email: "); String e = sc.nextLine();
    System.out.print("Password: "); String p = sc.nextLine();
    System.out.print("¿Registrar como administrador? (s/n): ");
    boolean esAdmin = sc.nextLine().equalsIgnoreCase("s");
    gestorUsuarios.registrar(n, e, p, esAdmin);
}

    private static void login() {
        System.out.print("Email: ");
        String e = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
            Usuario u = gestorUsuarios.login(e, p);
        if (u != null) { usuarioActivo = u; System.out.println("Bienvenido " + u.getNombre()); }
        else System.out.println("Credenciales inválidas.");
    }

    private static void pantallaPrincipal() {
        System.out.println("\n=== MENÚ PRINCIPAL === (Usuario: " + usuarioActivo.getNombre() + ")");
        System.out.println("1) Perfil");
        System.out.println("2) Avatar");
        System.out.println("3) Tienda");
        System.out.println("4) Materias");
        System.out.println("5) Inventario");
        System.out.println("6) Configuración");
        System.out.println("7) Cerrar sesión");
        System.out.print("Opción: ");
        String op = sc.nextLine();
        switch (op) {
            case "1": mostrarPerfil(); break;
            case "2": mostrarAvatar(); break;
            case "3": mostrarTienda(); break;
            case "4": menuMaterias(); break;
            case "5": usuarioActivo.getInventario().listar(); break;
            case "6": configurar(); break;
            case "7": usuarioActivo = null; System.out.println("Sesión cerrada."); break;
            default: System.out.println("Opción inválida."); break;
        }
    }

    private static void mostrarPerfil() {
        System.out.println("\n--- PERFIL ---");
        System.out.println("Nombre: " + usuarioActivo.getNombre());
        System.out.println("Email: " + usuarioActivo.getEmail());
        System.out.println(usuarioActivo.getEstadistica());
    }

   private static void mostrarAvatar() {
    System.out.println("\n--- AVATAR ---");
    usuarioActivo.getAvatar().mostrar();

    System.out.println("\n1) Equipar objeto del inventario");
    System.out.println("2) Volver");
    System.out.print("Opción: ");
    String op = sc.nextLine();

    switch (op) {
    case "1":
        Articulo a = usuarioActivo.getInventario().elegirArticulo(sc);
        if (a != null) {
            usuarioActivo.getAvatar().equipar(a);
        }
        break;

    case "2":
        return;

    default:
        System.out.println("⚠️ Opción inválida.");
}
   }

    // MENU MATERIAS
  private static void menuMaterias() {
    while (true) {
        System.out.println("\n--- MATERIAS ---");

        List<Materia> disponibles = gestorMaterias.getMateriasDisponibles();
        List<Materia> personales = usuarioActivo.getMaterias();

        System.out.println("\nTus materias actuales:");
        if (personales.isEmpty()) {
            System.out.println("  (No has añadido ninguna aún)");
        } else {
            for (int i = 0; i < personales.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + personales.get(i).getNombre());
            }
        }

        System.out.println("\nOpciones:");
        System.out.println("a) Añadir una materia disponible");
        System.out.println("v) Volver");
        System.out.print("Selecciona materia (número) o opción: ");
        String op = sc.nextLine().trim();

        if (op.equalsIgnoreCase("v")) return;

        if (op.equalsIgnoreCase("a")) {
            añadirMateriaDisponible(disponibles);
            continue;
        }

        try {
            int idx = Integer.parseInt(op) - 1;
            if (idx < 0 || idx >= personales.size()) {
                System.out.println("⚠️ Índice inválido.");
                continue;
            }
            entrarMateria(personales.get(idx));
        } catch (NumberFormatException ex) {
            System.out.println("⚠️ Opción inválida.");
        }
    }
}
  
  
  
  
   
    
    private static void añadirMateriaDisponible(List<Materia> disponibles) {
    System.out.println("\n--- MATERIAS DISPONIBLES ---");
    for (int i = 0; i < disponibles.size(); i++) {
        System.out.println((i + 1) + ") " + disponibles.get(i).getNombre());
    }
    System.out.print("Selecciona una materia para añadir: ");
    String op = sc.nextLine();
    try {
        int idx = Integer.parseInt(op) - 1;
        if (idx < 0 || idx >= disponibles.size()) {
            System.out.println("⚠️ Índice inválido.");
            return;
        }
        Materia seleccionada = disponibles.get(idx);
        usuarioActivo.agregarMateria(seleccionada);
        System.out.println("✅ Materia '" + seleccionada.getNombre() + "' añadida a tu lista.");
    } catch (NumberFormatException e) {
        System.out.println("⚠️ Opción inválida.");
    }
}


    private static void mostrarMateriasDisponibles() {
        List<Materia> disponibles = gestorMaterias.getMateriasDisponibles();
        System.out.println("\n--- MATERIAS DISPONIBLES ---");
        for (int i = 0; i < disponibles.size(); i++) System.out.println((i+1) + ") " + disponibles.get(i).getNombre());
        System.out.println("v) Volver");
        System.out.print("Selecciona una materia para añadir: ");
        String op = sc.nextLine();
        if (op.equalsIgnoreCase("v")) return;
        try {
            int idx = Integer.parseInt(op) - 1;
            if (idx < 0 || idx >= disponibles.size()) { System.out.println("Índice inválido."); return; }
            Materia seleccionada = disponibles.get(idx);
            usuarioActivo.agregarMateria(seleccionada);
        } catch (NumberFormatException e) { System.out.println("Opción inválida."); }
    }

    private static void eliminarMateriaUsuario() {
        List<Materia> personales = usuarioActivo.getMateriasUsuario();
        if (personales.isEmpty()) { System.out.println("\nNo tienes materias para eliminar."); return; }
        System.out.println("\n---ELIMINAR MATERIA ---");
        for (int i = 0; i < personales.size(); i++) System.out.println((i+1) + ") " + personales.get(i).getNombre());
        System.out.println("v) Volver");
        System.out.print("Selecciona la materia a eliminar: ");
        String op = sc.nextLine();
        if (op.equalsIgnoreCase("v")) return;
        try {
            int idx = Integer.parseInt(op) - 1;
            if (idx < 0 || idx >= personales.size()) { System.out.println("Índice inválido."); return; }
            Materia eliminada = personales.remove(idx);
            System.out.println("✅ Materia '" + eliminada.getNombre() + "' eliminada.");
        } catch (NumberFormatException e) { System.out.println("Opción inválida."); }
    }

    
     private static void menuAdministrador() {
    while (true) {
        System.out.println("\n=== MENÚ ADMINISTRADOR ===");
        System.out.println("1) Ver preguntas");
        System.out.println("2) Agregar pregunta");
        System.out.println("3) Editar pregunta");
        System.out.println("4) Eliminar pregunta");
        System.out.println("5) Volver al login");
        System.out.print("Opción: ");
        String op = sc.nextLine();

        switch (op) {
            case "1": verPreguntasAdmin(); break;
            case "2": agregarPreguntaAdmin(); break;
            case "3": editarPreguntaAdmin(); break;
            case "4": eliminarPreguntaAdmin(); break;
            case "5": usuarioActivo = null; return;
            default: System.out.println("Opción inválida.");
        }
    }
}

private static void verPreguntasAdmin() {
    Subtema s = seleccionarSubtema();
    if (s == null) return;
    ((Administrador) usuarioActivo).mostrarPreguntas(s);
}

private static void agregarPreguntaAdmin() {
    Subtema s = seleccionarSubtema();
    if (s == null) return;
    System.out.print("Enunciado: ");
    String texto = sc.nextLine();

    List<String> opciones = new ArrayList<>();
    for (int i = 1; i <= 3; i++) {
        System.out.print("Opción " + i + ": ");
        opciones.add(sc.nextLine());
    }

    int correcta = -1;
    while (correcta < 1 || correcta > 3) {
        System.out.print("Número de opción correcta (1-3): ");
        try {
            correcta = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            correcta = -1;
        }
    }

    ((Administrador) usuarioActivo).agregarPregunta(s, new Pregunta(texto, opciones, correcta - 1));
}

private static void editarPreguntaAdmin() {
    Subtema s = seleccionarSubtema();
    if (s == null) return;

    ((Administrador) usuarioActivo).mostrarPreguntas(s);
    System.out.print("Número de pregunta a editar: ");
    try {
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        System.out.print("Nuevo enunciado: ");
        String nuevo = sc.nextLine();
        ((Administrador) usuarioActivo).editarPregunta(s, idx, nuevo);
    } catch (Exception e) {
        System.out.println("❌ Error al editar: índice inválido.");
    }
}

private static void eliminarPreguntaAdmin() {
    Subtema s = seleccionarSubtema();
    if (s == null) return;

    ((Administrador) usuarioActivo).mostrarPreguntas(s);
    System.out.print("Número de pregunta a eliminar: ");
    try {
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        ((Administrador) usuarioActivo).eliminarPregunta(s, idx);
    } catch (Exception e) {
        System.out.println("❌ Error al eliminar: índice inválido.");
    }
}

private static Subtema seleccionarSubtema() {
    List<Materia> materias = gestorMaterias.getMateriasDisponibles();
    if (materias == null || materias.isEmpty()) {
        System.out.println("⚠️ No hay materias disponibles.");
        return null;
    }

    // Mostrar materias
    System.out.println("\n--- MATERIAS DISPONIBLES ---");
    for (int i = 0; i < materias.size(); i++) {
        System.out.println((i + 1) + ") " + materias.get(i).getNombre());
    }
    System.out.println("v) Volver / Cancelar");
    System.out.print("Selecciona la materia (número) o 'v': ");
    String entrada = sc.nextLine().trim();
    if (entrada.equalsIgnoreCase("v")) return null;

    int mIdx;
    try {
        mIdx = Integer.parseInt(entrada) - 1;
    } catch (NumberFormatException e) {
        System.out.println("⚠️ Opción inválida.");
        return null;
    }
    if (mIdx < 0 || mIdx >= materias.size()) {
        System.out.println("⚠️ Índice de materia inválido.");
        return null;
    }

    Materia mat = materias.get(mIdx);
    List<Subtema> subs = mat.getSubtemas();
    if (subs == null || subs.isEmpty()) {
        System.out.println("⚠️ La materia seleccionada no tiene subtemas.");
        return null;
    }

    // Mostrar subtemas
    System.out.println("\n--- SUBTEMAS DE " + mat.getNombre() + " ---");
    for (int i = 0; i < subs.size(); i++) {
        System.out.println((i + 1) + ") " + subs.get(i).getTitulo());
    }
    System.out.println("v) Volver / Cancelar");
    System.out.print("Selecciona el subtema (número) o 'v': ");
    entrada = sc.nextLine().trim();
    if (entrada.equalsIgnoreCase("v")) return null;

    int sIdx;
    try {
        sIdx = Integer.parseInt(entrada) - 1;
    } catch (NumberFormatException e) {
        System.out.println("⚠️ Opción inválida.");
        return null;
    }
    if (sIdx < 0 || sIdx >= subs.size()) {
        System.out.println("⚠️ Índice de subtema inválido.");
        return null;
    }

    return subs.get(sIdx);
}
        
        
    // ENTRAR MATERIA
    private static void entrarMateria(Materia m) {
        while (true) {
            System.out.println("\n--- MATERIA: " + m.getNombre() + " ---");
            List<Subtema> sub = m.getSubtemas();
            for (int i = 0; i < sub.size(); i++) System.out.println((i+1) + ") " + sub.get(i).getTitulo());
            System.out.println("v) Volver");
            System.out.print("Selecciona subtema: ");
            String op = sc.nextLine();
            if (op.equalsIgnoreCase("v")) return;
            try {
                int idx = Integer.parseInt(op) - 1;
                if (idx < 0 || idx >= sub.size()) { System.out.println("Índice inválido."); continue; }
                iniciarClase(m, sub.get(idx));
            } catch (NumberFormatException ex) { System.out.println("Opción inválida."); }
        }
    }

    private static void iniciarClase(Materia m, Subtema s) {
        System.out.println("\n>> Iniciando clase sobre: " + s.getTitulo());
        System.out.println("Controles: (1) Iniciar Pomodoro  (2) Pausar/Reanudar  (3) Detener y finalizar clase");

        boolean enClase = true;
        while (enClase) {
            System.out.print("Comando: ");
            String cmd = sc.nextLine().trim();
            switch (cmd) {
                case "1":
                    if (!gestorPomodoro.estaCorriendo()) gestorPomodoro.iniciar();
                    else System.out.println("Pomodoro ya en ejecución.");
                    break;
                case "2":
                    gestorPomodoro.pausar();
                    break;
                case "3":
                    if (gestorPomodoro.estaCorriendo()) gestorPomodoro.detener();
                    System.out.println("\nFinalizando clase...");
                    System.out.println("Se lanzará un pequeño cuestionario sobre el tema.");
                    int aciertos = gestorCuestionarios.lanzarYCalificar(s, sc);
                    int monedasGanadas = aciertos * GestorCuestionarios.MONEDAS_POR_ACIERTO;
                    if (monedasGanadas > 0) {
                        usuarioActivo.getEstadistica().sumarMonedas(monedasGanadas);
                        System.out.println("🏅 ¡Has ganado " + monedasGanadas + " monedas!");
                    } else {
                        System.out.println("No obtuviste monedas esta vez, ¡intenta de nuevo!");
                    }
                    enClase = false;
                    break;
                default:
                    System.out.println("Comando inválido. Usa 1, 2 o 3.");
                    break;
            }
        }
    }

    private static void mostrarTienda() {
        while (true) {
            System.out.println("\n---TIENDA ---");
            System.out.println("Monedas disponibles: " + usuarioActivo.getEstadistica().getMonedas());
            List<Articulo> lista = gestorTienda.getArticulos();
            for (int i = 0; i < lista.size(); i++) System.out.println((i+1) + ") " + lista.get(i));
            System.out.println("v) Volver");
            System.out.print("Selecciona un artículo para comprar: ");
            String op = sc.nextLine();
            if (op.equalsIgnoreCase("v")) return;
            try {
                int idx = Integer.parseInt(op) - 1;
                gestorTienda.comprarArticulo(idx, usuarioActivo);
            } catch (NumberFormatException e) { System.out.println("Opción inválida."); }
        }
    }

    private static void configurar() {
        System.out.println("\n--- CONFIGURACIÓN ---");
        System.out.println("Tiempo por defecto: 25 min trabajo / 5 min descanso");
        System.out.println("(Opciones de ajuste próximamente).");
    }
}