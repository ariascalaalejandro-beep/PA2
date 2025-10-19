/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;
import Dominio.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class ArchivoUsuarios {
    private final String ruta;

    public ArchivoUsuarios(String ruta) { this.ruta = ruta; }

    public void guardar(List<Usuario> usuarios) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(usuarios);
        } catch (Exception e) {
            System.err.println("Error guardar usuarios: " + e.getMessage());
        }
    }

    public List<Usuario> cargar() {
        File f = new File(ruta);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (List<Usuario>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error cargar usuarios: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
