/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.*;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Inicio de Sesión");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField usuarioField = new JTextField();
        JPasswordField claveField = new JPasswordField();
        JButton loginBtn = new JButton("Ingresar");
        JButton registrarBtn = new JButton("Registrar");

        setLayout(new GridLayout(5, 1));
        add(new JLabel("Usuario:"));
        add(usuarioField);
        add(new JLabel("Clave:"));
        add(claveField);
        add(loginBtn);
        add(registrarBtn);

        loginBtn.addActionListener(e -> {
            String usuario = usuarioField.getText();
            String clave = new String(claveField.getPassword());
            Usuario u = SistemaLogin.getInstancia().autenticar(usuario, clave);
            if (u != null) {
                JOptionPane.showMessageDialog(this, SistemaLogin.getInstancia().autorizar(u));
                new PanelAutorizacion(u).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Acceso denegado.");
            }
        });

        registrarBtn.addActionListener(e -> {
            new RegistroFrame().setVisible(true);
            dispose();
        });
    }
}

