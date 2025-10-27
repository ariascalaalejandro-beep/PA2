/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import Datos.BaseMemoria;
import Dominio.Administrador;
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

    public GestorUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void registrar(String nombre, String email, String password, boolean esAdmin) {
        if (!emailValido(email)) {
            System.out.println("❌ El correo no es válido. Debe contener '@' y '.'");
            return;
        }

        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            System.out.println("❌ El nombre solo puede contener letras.");
            return;
        }

        if (buscarPorEmail(email) != null) {
            System.out.println("❌ Ya existe un usuario con ese correo.");
            return;
        }

        Usuario nuevo = esAdmin
                ? new Administrador(nombre, email, password)
                : new UsuarioComun(nombre, email, password);

        usuarios.add(nuevo);
        System.out.println("✅ Usuario registrado correctamente: " + nombre +
                           (esAdmin ? " (ADMIN)" : ""));
    }

    public Usuario login(String email, String password) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                System.out.println("✅ Sesión iniciada correctamente.");
                return u;
            }
        }
        System.out.println("❌ Credenciales incorrectas.");
        return null;
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) return u;
        }
        return null;
    }

    private boolean emailValido(String email) {
        return email.contains("@") && email.contains(".");
    }
}

    