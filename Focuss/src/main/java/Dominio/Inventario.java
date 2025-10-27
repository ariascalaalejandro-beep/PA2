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
    private List<Articulo> articulos;

    public Inventario() {
        articulos = new ArrayList<>();
    }

    public void agregarArticulo(Articulo a) {
        if (a != null) articulos.add(a);
    }

    public void listar() {
        if (articulos.isEmpty()) {
            System.out.println("Inventario vacío.");
            return;
        }
        System.out.println("\n--- INVENTARIO ---");
        for (int i = 0; i < articulos.size(); i++) {
            System.out.println((i + 1) + ") " + articulos.get(i));
        }
    }

    public Articulo elegirArticulo(Scanner sc) {
        listar();
        if (articulos.isEmpty()) return null;

        System.out.print("Selecciona el número del artículo: ");
        String entrada = sc.nextLine().trim();
        try {
            int idx = Integer.parseInt(entrada) - 1;
            if (idx >= 0 && idx < articulos.size()) {
                return articulos.get(idx);
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida.");
        }
        return null;
    }

    public List<Articulo> getArticulos() {
        return articulos;
    }
}