/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.*;
import javax.swing.*;
import java.awt.*;

public class PanelAutorizacion extends JFrame {
    public PanelAutorizacion(Usuario usuario) {
        setTitle("Panel de Usuario");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel bienvenida = new JLabel("Bienvenido, " + usuario.getNombreUsuario());
        JLabel rol = new JLabel("Rol: " + usuario.getRol().getNombre());
        JLabel acceso = new JLabel(SistemaLogin.getInstancia().autorizar(usuario));
        JButton cerrarSesionBtn = new JButton("Cerrar sesión");

        setLayout(new GridLayout(4, 1));
        add(bienvenida);
        add(rol);
        add(acceso);
        add(cerrarSesionBtn);

        cerrarSesionBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Sesión cerrada.");
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
