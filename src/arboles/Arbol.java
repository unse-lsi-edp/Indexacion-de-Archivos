package arboles;

/**
 *
 * @author char.ly
 */
public abstract class Arbol {

    protected NodoBinario raiz;

    public Arbol() {

        this.raiz = null;

    }
    
    /**
     * 
     * @return verdadero si el arbol esta vacio
     */
    public boolean estaVacio(){
        
        return (raiz == null);
        
    }
    
    public NodoBinario getRaiz() {
        return raiz;
    }

    public void setRaiz(NodoBinario raiz) {
        this.raiz = raiz;
    }

}
