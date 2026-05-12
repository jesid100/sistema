package com.mycompany.sistemadetareas;

import java.io.*;
import java.util.List;

public class GestionarTareas {

    private String mensaje;
    private ListaTareas listaTareas = new ListaTareas();

    // AGREGAR
    public void agregarTarea(int id, String titulo, String descripcion, int prioridad,
            String fecha, String estado, int idUsuario, String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);

        if (existeTarea(id)) {
            mensaje = "Error: ya existe una tarea con ese ID";
            return;
        }

        Tarea t = new Tarea(id, titulo, descripcion, prioridad, fecha, estado, idUsuario);
        listaTareas.insertarOrdenado(t);
        mensaje = "Tarea agregada correctamente";

        try {
            reescribirArchivo(rutaAbsoluta);
        } catch (IOException e) {
            mensaje = "Error al guardar la tarea";
        }
    }

    // CARGAR DESDE TXT
    public void cargarTareas(String rutaAbsoluta) {
        listaTareas = new ListaTareas();

        File archivo = new File(rutaAbsoluta);
        if (archivo.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split("\\|");
                    if (datos.length == 7) {
                        int id = Integer.parseInt(datos[0]);
                        String titulo = datos[1];
                        String desc = datos[2];
                        int prioridad = Integer.parseInt(datos[3]);
                        String fecha = datos[4];
                        String estado = datos[5];
                        int idUsuario = Integer.parseInt(datos[6]);

                        listaTareas.insertarOrdenado(new Tarea(id, titulo, desc, prioridad, fecha, estado, idUsuario));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // LISTAR (todas o filtradas por usuario)
    public List<Tarea> listarTareas() {
        return listaTareas.obtenerTodas();
    }

    public List<Tarea> listarPorUsuario(int idUsuario) {
        List<Tarea> resultado = new java.util.ArrayList<>();
        for (Tarea t : listaTareas.obtenerTodas()) {
            if (t.getIdUsuario() == idUsuario) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    // EDITAR
    public void editarTarea(int id, String titulo, String descripcion, int prioridad,
            String fecha, String estado, int idUsuario, String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);

        // Eliminar la vieja y reinsertar con nuevos datos (mantiene orden por prioridad)
        if (listaTareas.eliminarPorId(id)) {
            listaTareas.insertarOrdenado(new Tarea(id, titulo, descripcion, prioridad, fecha, estado, idUsuario));
            mensaje = "Tarea editada correctamente";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
                mensaje = "Error al actualizar el archivo";
            }
        } else {
            mensaje = "No se encontró la tarea con ID: " + id;
        }
    }

    // ELIMINAR POR ID
    public void eliminarTarea(int id, String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);

        if (listaTareas.eliminarPorId(id)) {
            mensaje = "Tarea eliminada correctamente";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
                mensaje = "Error al eliminar del archivo";
            }
        } else {
            mensaje = "No se encontró la tarea con ID: " + id;
        }
    }

    // ELIMINAR PRIMERA (cabeza - mayor prioridad)
    public void eliminarPrimera(String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);
        Tarea eliminada = listaTareas.eliminarPrimera();
        if (eliminada != null) {
            mensaje = "Tarea '" + eliminada.getTitulo() + "' eliminada (primera)";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
            }
        } else {
            mensaje = "La lista está vacía";
        }
    }

    // ELIMINAR ÚLTIMA (cola - menor prioridad)
    public void eliminarUltima(String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);
        Tarea eliminada = listaTareas.eliminarUltima();
        if (eliminada != null) {
            mensaje = "Tarea '" + eliminada.getTitulo() + "' eliminada (última)";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
            }
        } else {
            mensaje = "La lista está vacía";
        }
    }

    // ELIMINAR PRIMERA TAREA DEL USUARIO (por fecha más próxima del usuario)
    public void eliminarPrimeraDeUsuario(int idUsuario, String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);
        List<Tarea> todas = listaTareas.obtenerTodas();
        // Busca la primera tarea que pertenece al usuario
        Tarea primera = null;
        for (Tarea t : todas) {
            if (t.getIdUsuario() == idUsuario) {
                primera = t;
                break;
            }
        }
        if (primera != null) {
            listaTareas.eliminarPorId(primera.getId());
            mensaje = "Primera tarea '" + primera.getTitulo() + "' eliminada correctamente";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
                mensaje = "Error al guardar cambios";
            }
        } else {
            mensaje = "No tienes tareas para eliminar";
        }
    }

    // ELIMINAR ÚLTIMA TAREA DEL USUARIO
    public void eliminarUltimaDeUsuario(int idUsuario, String rutaAbsoluta) {
        cargarTareas(rutaAbsoluta);
        List<Tarea> todas = listaTareas.obtenerTodas();
        // Busca la última tarea que pertenece al usuario
        Tarea ultima = null;
        for (Tarea t : todas) {
            if (t.getIdUsuario() == idUsuario) {
                ultima = t;
            }
        }
        if (ultima != null) {
            listaTareas.eliminarPorId(ultima.getId());
            mensaje = "Última tarea '" + ultima.getTitulo() + "' eliminada correctamente";
            try {
                reescribirArchivo(rutaAbsoluta);
            } catch (IOException e) {
                mensaje = "Error al guardar cambios";
            }
        } else {
            mensaje = "No tienes tareas para eliminar";
        }
    }

    // LISTAR POR USUARIO ORDENADO POR FECHA MÁS PRÓXIMA
    public List<Tarea> listarPorUsuarioOrdenadoPorFecha(int idUsuario) {
        List<Tarea> resultado = new java.util.ArrayList<>();
        for (Tarea t : listaTareas.obtenerTodas()) {
            if (t.getIdUsuario() == idUsuario) {
                resultado.add(t);
            }
        }
        // Ordenar por fecha ascendente (yyyy-MM-dd es comparable como string)
        resultado.sort((a, b) -> {
            try {
                java.time.LocalDate fa = java.time.LocalDate.parse(a.getFecha());
                java.time.LocalDate fb = java.time.LocalDate.parse(b.getFecha());
                return fa.compareTo(fb);
            } catch (Exception e) {
                return a.getFecha().compareTo(b.getFecha());
            }
        });
        return resultado;
    }

    // BUSCAR POR ID
    public Tarea buscarPorId(int id) {
        for (Tarea t : listaTareas.obtenerTodas()) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    // VALIDAR EXISTENCIA
    public boolean existeTarea(int id) {
        return buscarPorId(id) != null;
    }

    // REESCRIBIR TXT
    private void reescribirArchivo(String rutaAbsoluta) throws IOException {
        File archivo = new File(rutaAbsoluta);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo, false))) {
            for (Tarea t : listaTareas.obtenerTodas()) {
                writer.write(t.toString()); // usa el toString() con | que ya hicimos
                writer.newLine();
            }
        }
    }

    public String getMensaje() {
        return mensaje;
    }
}
