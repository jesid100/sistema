package com.mycompany.sistemadetareas;

public class ListaTareas {

    // Nodo interno de la lista doblemente enlazada
    private class Nodo {

        Tarea tarea;
        Nodo siguiente;
        Nodo anterior;

        public Nodo(Tarea tarea) {
            this.tarea = tarea;
            this.siguiente = null;
            this.anterior = null;
        }
    }

    private Nodo cabeza;
    private Nodo cola;
    private int tamano;

    public ListaTareas() {
        this.cabeza = null;
        this.cola = null;
        this.tamano = 0;
    }

  
    public void insertarOrdenado(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);

        // Lista vacía
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
            tamano++;
            return;
        }

        // Buscar la posición correcta según prioridad
        Nodo actual = cabeza;
        while (actual != null && actual.tarea.getPrioridad() <= tarea.getPrioridad()) {
            actual = actual.siguiente;
        }

        // Va al final
        if (actual == null) {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        } // Va al inicio
        else if (actual == cabeza) {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        } // Va en el medio
        else {
            nuevo.siguiente = actual;
            nuevo.anterior = actual.anterior;
            actual.anterior.siguiente = nuevo;
            actual.anterior = nuevo;
        }

        tamano++;
    }

    // Eliminar primera tarea (cabeza)
    public Tarea eliminarPrimera() {
        if (cabeza == null) {
            return null;
        }

        Tarea tareaEliminada = cabeza.tarea;

        if (cabeza == cola) {
            // Solo había un nodo
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }

        tamano--;
        return tareaEliminada;
    }

    // Eliminar última tarea (cola)
    public Tarea eliminarUltima() {
        if (cola == null) {
            return null;
        }

        Tarea tareaEliminada = cola.tarea;

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        tamano--;
        return tareaEliminada;
    }

    // Eliminar tarea por id (para editar o borrar desde el dashboard)
    public boolean eliminarPorId(int id) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.tarea.getId() == id) {
                if (actual == cabeza) {
                    eliminarPrimera();
                } else if (actual == cola) {
                    eliminarUltima();
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                    tamano--;
                }
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // Obtener todas las tareas como arreglo (para mostrar en JSP)
    public java.util.List<Tarea> obtenerTodas() {
        java.util.List<Tarea> lista = new java.util.ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            lista.add(actual.tarea);
            actual = actual.siguiente;
        }
        return lista;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamano() {
        return tamano;
    }
}
