/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.List;

public class Rol implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private List<String> permisos;

    public Rol(String nombre, List<String> permisos) {
        this.nombre = nombre;
        this.permisos = permisos;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean tienePermiso(String accion) {
        return permisos.contains(accion);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
