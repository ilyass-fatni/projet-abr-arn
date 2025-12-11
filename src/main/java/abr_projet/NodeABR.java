package abr_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/

/**
 * Nœud d’un Arbre Binaire de Recherche (ABR).
 *
 * @param <E> type des valeurs stockées
 */
public class NodeABR<E> {

    public E valeur;
    public NodeABR<E> gauche;
    public NodeABR<E> droite;
    public NodeABR<E> parent;

    public NodeABR(E valeur) {
        this.valeur = valeur;
    }

    /** Retourne le nœud ayant la valeur minimale dans ce sous-arbre */
    public NodeABR<E> minimum() {
        NodeABR<E> n = this;
        while (n.gauche != null) {
            n = n.gauche;
        }
        return n;
    }

    /** Retourne le successeur dans l’ordre croissant (infixe) */
    public NodeABR<E> successeur() {
        if (droite != null)
            return droite.minimum();

        NodeABR<E> n = this;
        NodeABR<E> p = parent;

        while (p != null && n == p.droite) {
            n = p;
            p = p.parent;
        }
        return p;
    }
}
