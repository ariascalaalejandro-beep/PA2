/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Articulo;
import Dominio.Usuario;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorTienda {

    private List<Articulo> articulos;

    public GestorTienda() {
        articulos = new ArrayList<>();
        inicializarArticulos();
    }

    private void inicializarArticulos() {
        articulos.add(new Articulo("Gafas de concentración", "Aumenta tu enfoque mental.", 50));
        articulos.add(new Articulo("Silla ergonómica", "Mejora tu postura para estudiar.", 80));
        articulos.add(new Articulo("Lámpara LED", "Ilumina tu escritorio de estudio.", 40));
        articulos.add(new Articulo("Café virtual", "Te da energía extra para un pomodoro.", 25));
        articulos.add(new Articulo("Audífonos Focus", "Aíslan el ruido exterior.", 70));
        articulos.add(new Articulo("Cuaderno digital", "Guarda notas importantes.", 30));
    }

    public List<Articulo> getArticulos() {
        return articulos;
    }

    public void comprarArticulo(int idx, Usuario u) {
        if (idx < 0 || idx >= articulos.size()) {
            System.out.println("❌ Opción inválida.");
            return;
        }

        Articulo a = articulos.get(idx);

        if (u.getEstadistica().getMonedas() >= a.getPrecio()) {
            u.getEstadistica().restarMonedas(a.getPrecio());
            u.getInventario().agregarArticulo(a);
            System.out.println("✅ Has comprado: " + a.getNombre());
        } else {
            System.out.println("❌ No tienes suficientes monedas.");
        }
    }
}
