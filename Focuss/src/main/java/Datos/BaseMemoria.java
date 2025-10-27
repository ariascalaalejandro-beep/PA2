/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;
import java.util.*;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class BaseMemoria {

    // Simula tablas de almacenamiento
    public static Map<String, Object> tablas = new HashMap<>();

    public static <T> void guardar(String clave, List<T> lista) {
        tablas.put(clave, lista);
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> cargar(String clave) {
        Object obj = tablas.get(clave);
        if (obj == null) return new ArrayList<>();
        return (List<T>) obj;
    }

    public static boolean existe(String clave) {
        return tablas.containsKey(clave);
    }

    public static void limpiar() {
        tablas.clear();
    }
}
