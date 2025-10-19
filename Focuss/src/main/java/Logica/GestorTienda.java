/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Articulo;
import Dominio.Recompensa;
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
        inicializar();
    }

    private void inicializar() {
        articulos.add(new Articulo("Sombrero de sabiduría", "Aumenta tu concentración", 50));
        articulos.add(new Articulo("Gafas del conocimiento", "Verás mejor", 80));
        articulos.add(new Articulo("Capa de productividad", "Te impulsa", 120));
        articulos.add(new Articulo("Café virtual", "Energía instantánea", 30));
    }

    public List<Articulo> getArticulos() { return articulos; }

    public boolean comprarArticulo(int index, Usuario usuario) {
        if (index < 0 || index >= articulos.size()) return false;
        Articulo a = articulos.get(index);
        int monedas = usuario.getEstadistica().getMonedas();
        if (monedas >= a.getPrecio()) {
            usuario.getEstadistica().sumarMonedas(-a.getPrecio());
            usuario.getInventario().agregar(new Recompensa(a.getNombre(), a.getDescripcion()));
            System.out.println("✅ Has comprado: " + a.getNombre());
            return true;
        } else {
            System.out.println("❌ No tienes suficientes monedas.");
            return false;
        }
    }
}
