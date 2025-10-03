package arboles;

/**
 *
 * @author char.ly
 */
public class ArbolBusqueda extends ArbolBinario {

    public ArbolBusqueda() {
        super();
    }

    public void insertar(Comparable dato) {
        insertar(raiz, dato);
    }

    /**
     * Inserta un dato en un arbol binario de busqueda
     *
     * @param raiz la raiz del arbol
     * @param dato dato a insertar
     */
    public void insertar(NodoBinario raiz, Comparable dato) {
        
        if(raiz == null){
            this.raiz = new NodoBinario(dato);
            return;
        }
        
        if (raiz.getDato().compareTo(dato) != 0) {

            if (raiz.getDato().compareTo(dato) > 0) {

                if (raiz.getIzquierdo() == null) {
                    raiz.setIzquierdo(new NodoBinario(dato));
                } else {
                    insertar(raiz.getIzquierdo(), dato);
                }

            } else {

                if (raiz.getDerecho() == null) {
                    raiz.setDerecho(new NodoBinario(dato));
                } else {
                    insertar(raiz.getDerecho(), dato);
                }

            }

        } else {
            System.out.println("Dato duplicado!");
        }
    }

    /**
     * Busca un nodo en un arbol binario de busqueda.
     *
     * @param raiz la raíz del arbol
     * @param entrada el parámetro de busqueda
     * @return el nodo que contiene el dato encontrado, o null si no se
     * encuentra
     */
    public NodoBinario buscar(NodoBinario raiz, Comparable entrada) {

        if (raiz == null) {
            System.out.println("El elemento:\n" + entrada.toString() + "\nno se encuentra en el arbol");
            return null;
        }

        int comparacion = raiz.getDato().compareTo(entrada);
        if (comparacion == 0) {
            return raiz;
        } else if (comparacion > 0) {
            return buscar(raiz.getDerecho(), entrada); // Buscar en el subárbol derecho
        } else {
            return buscar(raiz.getIzquierdo(), entrada); // Buscar en el subárbol izquierdo
        }

    }

    /**
     * Busca unicamente con el dato.
     *
     * @param dato dato a ser buscado
     * @return el nodo que contiene al dato
     */
    public NodoBinario buscar(Comparable dato) {

        return buscar(raiz, dato);
    }

    /**
     * Elimina un nodo de un arbol binario de búsqueda.
     *
     * @param dato el dato a eliminar
     * @return el nodo eliminado, o null si el dato no se encuentra en el arbol
     */
    public NodoBinario eliminar(Comparable dato) {

        NodoBinario raizSubarbol = buscar(raiz, dato);
        if (raizSubarbol == null) {
            return null;
        }
        if (raizSubarbol.getDerecho() != null) {
            if (raizSubarbol.getIzquierdo() != null) {
                raizSubarbol = reorganizar(raizSubarbol);
            } else {
                raizSubarbol.setDerecho(raizSubarbol.getDerecho());
            }
        } else {
            raizSubarbol.setIzquierdo(raizSubarbol.getIzquierdo());
        }
        return raizSubarbol;

    }

    /**
     * Reestructura un arbol binario de busqueda cuando se elimina un nodo que
     * tiene dos hijos. Se implementa con el "mayor de los menores".
     *
     * @param actual nodo a eliminar
     * @return el nodo eliminado
     */
    public NodoBinario reorganizar(NodoBinario actual) {

        NodoBinario mayorMenores = actual.getIzquierdo();
        NodoBinario padreMayorMenores = actual;

        // Se busca en este bucle el mayor de los menores
        while (mayorMenores.getDerecho() != null) {
            padreMayorMenores = mayorMenores;
            mayorMenores = mayorMenores.getDerecho();
        }
        actual.setDato(mayorMenores.getDato()); // Se reemplaza por el mayor de la rama menor.

        if (padreMayorMenores == actual) {
            padreMayorMenores.setIzquierdo(mayorMenores.getIzquierdo());
        } else {
            padreMayorMenores.setDerecho(mayorMenores.getIzquierdo());
        }
        return actual;
    }
}
