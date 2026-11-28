package com.uthh.edd.unidad2.listas.Unidad2.Colas;

/**
 * Representa un nodo de la cola.
 * @author Madison Hashim Vazquez Bautista
 * @param <T> tipo de dato almacenado
 */
public class Nodo<T> {
    private T dato;
    private Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * @return dato almacenado
     */
    public T getDato() {
        return dato;
    }

    /**
     * @param dato dato que se desea almacenar
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * @return siguiente nodo
     */
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    /**
     * @param siguiente referencia al siguiente nodo
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}