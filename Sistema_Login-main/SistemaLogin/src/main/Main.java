/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import vista.*;
import modelo.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        SistemaLogin sistema = SistemaLogin.getInstancia();

        // Usuarios iniciales solo si no existen
        if (sistema.autenticar("juan", "1234") == null)
            sistema.registrarUsuario(new Usuario("juan", "1234", new Rol("Personal", Arrays.asList("LECTURA"))));
        if (sistema.autenticar("ana", "claveSegura") == null)
            sistema.registrarUsuario(new Usuario("ana", "claveSegura", new Rol("Administrador del Sistema", Arrays.asList("GESTIÓN_TOTAL"))));

        new LoginFrame().setVisible(true);
    }
}
