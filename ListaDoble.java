import java.util.*;

public class ListaDoble<T extends Comparable<T>> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;

    // Adicionar (en orden ascendente)
    public void adicionar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else if (dato.compareTo(cabeza.dato) < 0) {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null && actual.siguiente.dato.compareTo(dato) < 0) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            if (actual.siguiente != null)
                actual.siguiente.anterior = nuevo;
            else
                cola = nuevo;
            actual.siguiente = nuevo;
            nuevo.anterior = actual;
        }
    }

    public void mostrarAdelante() {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    public void mostrarAtras() {
        Nodo<T> actual = cola;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.anterior;
        }
        System.out.println();
    }

    public void ordenarDescendente() {
        Nodo<T> actual = cabeza;
        Nodo<T> temp = null;
        while (actual != null) {
            temp = actual.anterior;
            actual.anterior = actual.siguiente;
            actual.siguiente = temp;
            actual = actual.anterior;
        }
        if (temp != null)
            cabeza = temp.anterior;
    }

    public void mostrarModas() {
        if (cabeza == null) return;

        Map<T, Integer> conteo = new HashMap<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            conteo.put(actual.dato, conteo.getOrDefault(actual.dato, 0) + 1);
            actual = actual.siguiente;
        }

        int max = Collections.max(conteo.values());
        System.out.print("Moda(s): ");
        for (T key : conteo.keySet()) {
            if (conteo.get(key) == max)
                System.out.print(key + " ");
        }
        System.out.println();
    }

    public void mostrarGrafico() {
        Map<T, Integer> conteo = new LinkedHashMap<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            conteo.put(actual.dato, conteo.getOrDefault(actual.dato, 0) + 1);
            actual = actual.siguiente;
        }

        for (T key : conteo.keySet()) {
            System.out.print(key + " ");
            for (int i = 0; i < conteo.get(key); i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public boolean existe(T valor) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(valor)) return true;
            actual = actual.siguiente;
        }
        return false;
    }

    public void eliminarUna(T valor) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(valor)) {
                if (actual == cabeza) cabeza = cabeza.siguiente;
                if (actual == cola) cola = cola.anterior;
                if (actual.anterior != null) actual.anterior.siguiente = actual.siguiente;
                if (actual.siguiente != null) actual.siguiente.anterior = actual.anterior;
                return;
            }
            actual = actual.siguiente;
        }
    }

    public void eliminarTodas(T valor) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(valor)) {
                if (actual == cabeza) cabeza = cabeza.siguiente;
                if (actual == cola) cola = cola.anterior;
                if (actual.anterior != null) actual.anterior.siguiente = actual.siguiente;
                if (actual.siguiente != null) actual.siguiente.anterior = actual.anterior;
            }
            actual = actual.siguiente;
        }
    }
}
