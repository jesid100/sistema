package com.mycompany.sistemadetareas;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    public void cargarUsuarios(String rutaAbsoluta) {
        usuarios.clear();
        File archivo = new File(rutaAbsoluta);
        if (archivo.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split("\\|");
                    if (datos.length == 3) {
                        int id = Integer.parseInt(datos[0].trim());
                        String nombre = datos[1].trim();
                        String password = datos[2].trim();
                        usuarios.add(new Usuario(nombre, id, password));
                    }
                }
            } catch (IOException e) {
            }
        }
    }

    public Usuario validarLogin(int id, String password, String rutaAbsoluta) {
        cargarUsuarios(rutaAbsoluta);
        for (Usuario u : usuarios) {
            if (u.getId() == id && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    // Registrar nuevo usuario
    public String registrarUsuario(int id, String nombre, String password, String rutaAbsoluta) {
        cargarUsuarios(rutaAbsoluta);

        // Verificar que el ID no exista
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return "Error: ya existe un usuario con ese ID";
            }
        }

        // Agregar y guardar
        usuarios.add(new Usuario(nombre, id, password));
        try {
            guardarUsuarios(rutaAbsoluta);
            return "ok";
        } catch (IOException e) {
            return "Error al guardar el usuario";
        }
    }

    private void guardarUsuarios(String rutaAbsoluta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaAbsoluta, false))) {
            for (Usuario u : usuarios) {
                bw.write(u.getId() + "|" + u.getNombre() + "|" + u.getPassword());
                bw.newLine();
            }
        }
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}
