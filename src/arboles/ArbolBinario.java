package arboles;

/**
 *
 * @author char.ly
 */
public class ArbolBinario extends Arbol {

    public ArbolBinario() {
        super();
    }

    public void preorden(NodoBinario r) {

        if (r != null) {
            System.out.println(r.getDato().toString());
            preorden(r.getIzquierdo());
            preorden(r.getDerecho());
        }
    }

    public void enorden(NodoBinario r) {
        
        if (r != null) {
            enorden(r.getIzquierdo());
            System.out.println(r.getDato().toString());
            enorden(r.getDerecho());
        }
    }

    public void postorden(NodoBinario r) {
        
        if (r != null) {
            postorden(r.getIzquierdo());
            postorden(r.getDerecho());
            System.out.println(r.getDato().toString());
        }
    }
    
    
}
