package com.uthh.edd.unidad2.listas.Unidad2.Colas;

/**
 * Implementa una cola mediante nodos enlazados.
 * @author Madison Hashim Vazquez Bautista
 * @param <T> tipo de dato almacenado
 */
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> ultimo;
    private int tamanio;

    public Cola() {
        this.frente = null;
        this.ultimo = null;
        this.tamanio = 0;
    }

    /**
     * Inserta un elemento al final de la cola.
     * @param valor dato que se desea insertar
     */
    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);

        if (isEmpty()) {
            frente = nuevo; // Primer elemento de la cola
        } else {
            ultimo.setSiguiente(nuevo); // Conecta con el último nodo
        }

        ultimo = nuevo;
        tamanio++;
    }

    /**
     * Elimina y devuelve el elemento del frente.
     * @return valor eliminado
     * @throws IllegalStateException si la cola está vacía
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }

        T valor = frente.getDato();
        frente = frente.getSiguiente();

        if (frente == null) {
            ultimo = null; // La cola quedó vacía
        }

        tamanio--;
        return valor;
    }

    /**
     * Consulta el frente sin eliminarlo.
     * @return valor del frente
     * @throws IllegalStateException si la cola está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }

        return frente.getDato();
    }

    /**
     * Verifica si la cola está vacía.
     * @return true si está vacía, false en caso contrario
     */
    public boolean isEmpty() {
        return frente == null;
    }

    /**
     * Obtiene la cantidad de elementos de la cola.
     * @return tamaño de la cola
     */
    public int size() {
        return tamanio;
    }
}