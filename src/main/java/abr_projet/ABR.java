package abr_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/

import java.util.*;

/**
 * Implémentation d'un Arbre Binaire de Recherche (ABR).
 *
 * @param <E> type des valeurs stockées
 */
public class ABR<E> extends AbstractCollection<E> {

    /** Racine de l’arbre */
    private NodeABR<E> racine;

    /** Nombre total d’éléments insérés */
    private int taille = 0;

    /** Comparateur pour l’ordre */
    private final Comparator<? super E> comparateur;


    /* -------------------------------------------------------------------------
       Constructeurs
     ------------------------------------------------------------------------- */

    /** Utilise l'ordre naturel des objets */
    public ABR() {
        this.comparateur = (a, b) -> ((Comparable<E>) a).compareTo(b);
    }

    /** Utilise un comparateur fourni */
    public ABR(Comparator<? super E> comp) {
        this.comparateur = comp;
    }

    /** Construit l’arbre en ajoutant tous les éléments d’une collection */
    public ABR(Collection<? extends E> c) {
        this();
        ajouterTous(c);
    }


    /* -------------------------------------------------------------------------
       Ajout d’un élément
     ------------------------------------------------------------------------- */

    @Override
    public boolean add(E valeur) {
        inserer(valeur);
        return true;
    }

    private void inserer(E valeur) {
        NodeABR<E> nouveau = new NodeABR<>(valeur);
        NodeABR<E> courant = racine;
        NodeABR<E> parent = null;

        while (courant != null) {
            parent = courant;
            if (comparateur.compare(valeur, courant.valeur) < 0)
                courant = courant.gauche;
            else
                courant = courant.droite;
        }

        nouveau.parent = parent;

        if (parent == null) {
            racine = nouveau; // premier élément
        } else if (comparateur.compare(valeur, parent.valeur) < 0) {
            parent.gauche = nouveau;
        } else {
            parent.droite = nouveau;
        }

        taille++;
    }

    /** Ajout d’une collection (tu voulais garder cette méthode) */
    public boolean ajouterTous(Collection<? extends E> c) {
        for (E e : c) add(e);
        return true;
    }


    /* -------------------------------------------------------------------------
       Recherche
     ------------------------------------------------------------------------- */

    private NodeABR<E> rechercher(Object obj) {
        E cle = (E) obj;
        NodeABR<E> courant = racine;

        while (courant != null) {
            int cmp = comparateur.compare(cle, courant.valeur);
            if (cmp == 0) return courant;
            courant = (cmp < 0) ? courant.gauche : courant.droite;
        }

        return null;
    }


    /* -------------------------------------------------------------------------
       Suppression
     ------------------------------------------------------------------------- */

    public boolean supprimer(Object obj) {
        NodeABR<E> cible = rechercher(obj);
        if (cible == null) return false;

        supprimerNoeud(cible);
        taille--;
        return true;
    }

    private void supprimerNoeud(NodeABR<E> z) {

        NodeABR<E> nSup;
        if (z.gauche == null || z.droite == null)
            nSup = z;
        else
            nSup = z.successeur();

        NodeABR<E> enfant = (nSup.gauche != null) ? nSup.gauche : nSup.droite;

        if (enfant != null)
            enfant.parent = nSup.parent;

        if (nSup.parent == null)
            racine = enfant;
        else if (nSup == nSup.parent.gauche)
            nSup.parent.gauche = enfant;
        else
            nSup.parent.droite = enfant;

        if (nSup != z)
            z.valeur = nSup.valeur;
    }


    /* -------------------------------------------------------------------------
       Itérateur (parcours infixe)
     ------------------------------------------------------------------------- */

    @Override
    public Iterator<E> iterator() {
        return new IterateurABR();
    }

    private class IterateurABR implements Iterator<E> {

        NodeABR<E> courant = (racine == null) ? null : racine.minimum();
        NodeABR<E> precedent = null;

        @Override
        public boolean hasNext() {
            return courant != null;
        }

        @Override
        public E next() {
            if (courant == null)
                throw new NoSuchElementException();

            precedent = courant;
            courant = courant.successeur();
            return precedent.valeur;
        }

        @Override
        public void remove() {
            if (precedent == null)
                throw new IllegalStateException();

            courant = precedent.successeur();
            supprimerNoeud(precedent);
            precedent = null;
        }
    }


    /* -------------------------------------------------------------------------
       Taille
     ------------------------------------------------------------------------- */

    @Override
    public int size() {
        return taille;
    }


    /* -------------------------------------------------------------------------
       Affichage facultatif
     ------------------------------------------------------------------------- */

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        afficher(racine, sb, 0);
        return sb.toString();
    }

    private void afficher(NodeABR<E> n, StringBuilder sb, int prof) {
        if (n == null) return;
        afficher(n.droite, sb, prof + 1);
        sb.append(" ".repeat(prof * 3)).append(n.valeur).append("\n");
        afficher(n.gauche, sb, prof + 1);
    }
}
