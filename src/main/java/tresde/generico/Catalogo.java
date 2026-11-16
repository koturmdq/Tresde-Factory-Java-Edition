package tresde.generico;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Catalogo<T> implements Iterable<T> {

    private final List<T> elementos = new ArrayList<>();

    // Agrega un elemento
    public void agregar(T elemento) {
        if (elemento != null)
            elementos.add(elemento);
    }

    //Elimina un elemento, devuelve true si estaba
    public boolean eliminar(T elemento) {
        return elementos.remove(elemento);
    }

    // Devuelve el elemento que esta en la posición indicada
    public T obtener(int indice) {
        return elementos.get(indice);
    }

    // Devuelve una copia de la lista completa
    public List<T> obtenerTodos() {
        return new ArrayList<>(elementos);
    }

    public int cantidad() {
        return elementos.size();
    }

    public boolean estaVacio() {
        return elementos.isEmpty();
    }

    public void vaciar() {
        elementos.clear();
    }

    @Override
    public Iterator<T> iterator() {
        return elementos.iterator();
    }
}
