/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;
import Dominio.Materia;
import Dominio.Materia;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class ArchivoMaterias {
    private final String ruta;

    public ArchivoMaterias(String ruta) { this.ruta = ruta; }

    public void guardar(List<Materia> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(lista);
        } catch (Exception e) { System.err.println("Error guardar materias: " + e.getMessage()); }
    }

    public List<Materia> cargar() {
        File f = new File(ruta);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (List<Materia>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error cargar materias: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}