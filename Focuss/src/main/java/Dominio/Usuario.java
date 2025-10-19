/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Drakyc AlarkaSG
 */
public abstract class Usuario {
    protected String id;
    protected String nombre;
    protected String email;
    protected String password;
    protected Estadistica estadistica;
    protected Inventario inventario;
    protected List<Materia> materiasUsuario;

    public Usuario(String id, String nombre, String email, String password) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.estadistica = new Estadistica();
        this.inventario = new Inventario();
        this.materiasUsuario = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public boolean checkPassword(String p) { return password != null && password.equals(p); }
    public Estadistica getEstadistica() { return estadistica; }
    public Inventario getInventario() { return inventario; }

    // Materias personales
    public List<Materia> getMateriasUsuario() { return materiasUsuario; }

    public void agregarMateria(Materia m) {
        boolean ya = materiasUsuario.stream().anyMatch(x -> x.getNombre().equalsIgnoreCase(m.getNombre()));
        if (!ya) {
            materiasUsuario.add(m);
            System.out.println("✅ Materia '" + m.getNombre() + "' añadida.");
        } else {
            System.out.println("⚠️ Ya tienes esa materia.");
        }
    }
    
    private Avatar avatar = new Avatar();

    public Avatar getAvatar() {
    return avatar;
}
}