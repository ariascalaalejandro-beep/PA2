/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.Optional;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Avatar {

    private Articulo equipado;

    public void equipar(Articulo a) {
        this.equipado = a;
        System.out.println("🎽 Has equipado: " + a.getNombre());
    }

    public Optional<Articulo> getEquipado() {
        return Optional.ofNullable(equipado);
    }

    public void mostrar() {
        System.out.println("\n🧍 Tu avatar:");
        if (equipado != null) {
            System.out.println("• Equipado actualmente: " + equipado.getNombre());
            System.out.println("  Descripción: " + equipado.getDescripcion());
        } else {
            System.out.println("• No tienes ningún artículo equipado aún.");
        }
    }
}
