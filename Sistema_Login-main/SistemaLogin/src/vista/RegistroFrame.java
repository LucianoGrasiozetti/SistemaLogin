/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.*;
import javax.swing.*;
import java.awt.GridLayout;
import java.util.*;
import java.util.Arrays;

public class RegistroFrame extends JFrame {
    public RegistroFrame() {
        setTitle("Registro de Usuario");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField usuarioField = new JTextField();
        JPasswordField claveField = new JPasswordField();
        JComboBox<String> rolBox = new JComboBox<>(new String[]{
            "Personal", "Jefe de Área", "Gerente", "Director", "Supervisor", "Administrador del Sistema"
        });
        JButton registrarBtn = new JButton("Registrar");

        setLayout(new GridLayout(7, 1));
        add(new JLabel("Nuevo Usuario:"));
        add(usuarioField);
        add(new JLabel("Clave:"));
        add(claveField);
        add(new JLabel("Rol:"));
        add(rolBox);
        add(registrarBtn);

        registrarBtn.addActionListener(e -> {
            String nombre = usuarioField.getText();
            String clave = new String(claveField.getPassword());
            String rolNombre = (String) rolBox.getSelectedItem();

            List<String> permisos;
            switch (rolNombre) {
                case "Personal":
                    permisos = Arrays.asList("LECTURA");
                    break;
                case "Jefe de Área":
                    permisos = Arrays.asList("LECTURA", "EDICIÓN");
                    break;
                case "Gerente":
                    permisos = Arrays.asList("LECTURA", "EDICIÓN", "APROBACIÓN");
                    break;
                case "Director":
                    permisos = Arrays.asList("LECTURA", "EDICIÓN", "APROBACIÓN", "DECISIÓN");
                    break;
                case "Supervisor":
                    permisos = Arrays.asList("LECTURA", "CONTROL");
                    break;
                default:
                    permisos = Arrays.asList("GESTIÓN_TOTAL");
                    break;
            }

            Rol rol = new Rol(rolNombre, permisos);
            SistemaLogin.getInstancia().registrarUsuario(new Usuario(nombre, clave, rol));
            JOptionPane.showMessageDialog(this, "Usuario registrado con éxito.");
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
