/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Inventario {
    private List<Recompensa> lista;

    public Inventario() { lista = new ArrayList<>(); }

    public void agregar(Recompensa r) { lista.add(r); }

    public void listar() {
        if (lista.isEmpty()) System.out.println("No tienes recompensas.");
        else {
            System.out.println("Inventario:");
            for (Recompensa r : lista) System.out.println(" - " + r);
        }
    }
    
    public Articulo elegirArticulo(Scanner sc) {
    if (articulos.isEmpty()) {
        System.out.println("Tu inventario está vacío.");
        return null;
    }
    System.out.println("\n--- INVENTARIO ---");
    for (int i = 0; i < articulos.size(); i++) {
        System.out.println((i + 1) + ") " + articulos.get(i));
    }
    System.out.print("Selecciona número de artículo: ");
    try {
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        if (idx >= 0 && idx < articulos.size()) {
            return articulos.get(idx);
        }
    } catch (NumberFormatException e) {
        System.out.println("Entrada inválida.");
    }
    return null;
}
}

