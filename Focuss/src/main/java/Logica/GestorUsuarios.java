/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Dominio.Usuario;
import Dominio.UsuarioComun;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author Drakyc AlarkaSG
 */
public class GestorUsuarios {
    private List<Usuario> usuarios;

    public GestorUsuarios() { usuarios = new ArrayList<>(); }

    public boolean correoExistente(String email) {
        return usuarios.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public Usuario registrar(String nombre, String email, String password) {
        String id = UUID.randomUUID().toString();
        Usuario u = new UsuarioComun(id, nombre, email, password);
        usuarios.add(u);
        return u;
    }

    public Usuario login(String email, String password) {
        return usuarios.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.checkPassword(password))
                .findFirst().orElse(null);
    }
}
