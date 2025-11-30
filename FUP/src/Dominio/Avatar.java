/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Drakyc AlarkaSG
 */
public class Avatar {
    private Articulo equipado;

    public void equipar(Articulo articulo) {
        if (articulo == null) {
            System.out.println("No se seleccionó ningún artículo para equipar.");
            return;
        }
        this.equipado = articulo;
        System.out.println("Has equipado: " + articulo.getNombre());
    }

    public Articulo getEquipado() { return equipado; }

    @Override
    public String toString() {
        return (equipado != null)
                ? "Avatar equipado con: " + equipado.getNombre()
                : "Avatar sin equipo.";
    }

    public void mostrar() {
    System.out.println("🧍‍♂️ --- ESTADO DEL AVATAR ---");
    if (equipado != null) {
        System.out.println("Equipado con: " + equipado.getNombre());
        System.out.println("Descripción: " + equipado.getDescripcion());
    } else {
        System.out.println("El avatar no tiene ningún artículo equipado.");
    }
}
}
