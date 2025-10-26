/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.*;
import java.util.*;

public class SistemaLogin {
    private static SistemaLogin instancia;
    private List<Usuario> listaUsuarios = new ArrayList<>();
    private final String archivoUsuarios = "usuarios.dat";

    private SistemaLogin() {
        cargarUsuarios();
    }

    public static SistemaLogin getInstancia() {
        if (instancia == null) instancia = new SistemaLogin();
        return instancia;
    }

    public void registrarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
        guardarUsuarios();
    }

    public Usuario autenticar(String nombre, String clave) {
        for (Usuario u : listaUsuarios) {
            if (u.getNombreUsuario().equals(nombre) && u.validarClave(clave)) {
                return u;
            }
        }
        return null;
    }

    public String autorizar(Usuario usuario) {
        String rol = usuario.getRol().getNombre();
        switch (rol) {
            case "Administrador del Sistema": return "Acceso completo.";
            case "Gerente": return "Acceso a informes y aprobaciones.";
            case "Director": return "Acceso a decisiones estratégicas.";
            case "Supervisor": return "Acceso a control de operaciones.";
            case "Jefe de Área": return "Acceso a edición de datos.";
            case "Personal": return "Acceso solo lectura.";
            default: return "Rol desconocido.";
        }
    }

    private void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoUsuarios))) {
            oos.writeObject(listaUsuarios);
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarUsuarios() {
        File archivo = new File(archivoUsuarios);
        if (!archivo.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoUsuarios))) {
            listaUsuarios = (List<Usuario>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
    }
}
