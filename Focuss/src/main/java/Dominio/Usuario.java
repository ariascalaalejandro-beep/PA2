/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class Usuario {
    private String nombre;
    private String email;
    private String password;
    private Estadistica estadistica;
    private Inventario inventario;
    private Avatar avatar;

    public Usuario(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.estadistica = new Estadistica();
        this.inventario = new Inventario();
        this.avatar = new Avatar();
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Estadistica getEstadistica() { return estadistica; }
    public Inventario getInventario() { return inventario; }
    public Avatar getAvatar() { return avatar; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "Usuario: " + nombre + " (" + email + ")";
    }
    
 private List<Materia> materias = new ArrayList<>();

public List<Materia> getMaterias() {
    return materias;
}

public void agregarMateria(Materia m) {
    if (m != null && !materias.contains(m)) {
        materias.add(m);
        System.out.println("📚 Materia agregada: " + m.getNombre());
    } else {
        System.out.println("⚠️ Ya tienes esa materia o es inválida.");
    }
}

    public List<Materia> getMateriasUsuario() {
    return materias; // devuelve la lista real
}


}