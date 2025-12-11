package arn_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/


/*
 * Classe représentant un nœud dans un Arbre Rouge-Noir (ARN)
 * Chaque nœud contient une clé, un parent, un fils gauche, un fils droit et une couleur.
 */

public class NodeARN<E> {
    E cle;
    NodeARN<E> gauche;
    NodeARN<E> droit;
    NodeARN<E> parent;
    String couleur; // "Rouge" ou "Noir"

    public NodeARN(E cle) {
        this.cle = cle;
        this.gauche = null;
        this.droit = null;
        this.parent = null;
        this.couleur = "Rouge"; // par défaut, un nœud inséré est rouge
    }

    /**
     * Renvoie le nœud avec la clé minimale dans le sous-arbre.
     */
    public NodeARN<E> minimum(NodeARN<E> sentinelle) {
        NodeARN<E> courant = this;
        while (courant.gauche != sentinelle) {
            courant = courant.gauche;
        }
        return courant;
    }

    /**
     * Renvoie le successeur dans l'ordre infixe.
     */
    public NodeARN<E> suivant(NodeARN<E> sentinelle) {
        if (this.droit != sentinelle) {
            return this.droit.minimum(sentinelle);
        }
        NodeARN<E> x = this;
        NodeARN<E> y = this.parent;
        while (y != sentinelle && x == y.droit) {
            x = y;
            y = y.parent;
        }
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NodeARN<?> node = (NodeARN<?>) o;
        return cle.equals(node.cle);
    }

    @Override
    public int hashCode() {
        return cle.hashCode();
    }
}
