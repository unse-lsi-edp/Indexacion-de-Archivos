package arboles;

/**
 * Clase generica que representa los nodos de un arbol binario.
 * Recordar que cuando se implementa la interfaz Comparable, el metodo 
 * compareTo() devuelve un numero que representa la diferencia entre la 
 * referencia que llama al metodo y el parametro que manda, utilizando alguno
 * de los atributos de T. 
 * 
 * Por ejemplo, si tenemos una clase Persona cuyo atributo es la edad, y dos
 * instancias de persona p1 y p2, el metodo p1.compareTo(p2) devolvera la
 * resta e1.edad-p2.edad
 * @author char.ly
 * @param <T> dato que contendra el nodo
 */
public class NodoBinario<T extends Comparable<T>> {
    
    private NodoBinario<T> izquierdo;
    private NodoBinario<T> derecho;
    private T dato; // Recordar revisar el metodo toString()

    public NodoBinario(T dato) {
        this.izquierdo = null;
        this.derecho = null;
        this.dato = dato;
    }

    public NodoBinario<T> getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoBinario<T> izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoBinario<T> getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoBinario<T> derecho) {
        this.derecho = derecho;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

}
