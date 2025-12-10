package abr_projet;
/*
 * @author ck222951 - khalil chafik.
 */

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
/**
 * Classe représentant un arbre binaire de recherche (ABR).
 * 
 * @param <E> Le type des éléments contenus dans l'arbre. Les éléments doivent
 *           être comparables ou un comparateur personnalisé doit être fourni.
 */
public class ABR<E> extends AbstractCollection<E> {
    private Noeud racine;
    private int taille;
    private final Comparator<? super E> comparateur;
    /**
     * Classe interne représentant un nœud de l'arbre.
     */
    private class Noeud {
        E cle;
        Noeud gauche, droit, parent;
        
        /**
         * Constructeur du nœud avec une clé donnée.
         * 
         * @param cle La clé associée au nœud.
         */
        Noeud(E cle) {
            this.cle = cle;
        }
        /**
         * Définit une nouvelle clé pour ce nœud.
         * 
         * @param c La nouvelle clé.
         */
        public void setCle(E c) {
            cle = c;
        }
        /**
         * Renvoie le nœud contenant la clé minimale dans le sous-arbre.
         * 
         * @return Le nœud avec la clé minimale.
         */
        Noeud minimum() {
            Noeud courant = this;
            while (courant.gauche != null) {
                courant = courant.gauche;
            }
            return courant;
        }
        /**
         * Renvoie le successeur du nœud dans l'ordre infixe.
         * 
         * @return Le successeur ou null si aucun successeur.
         */
        Noeud suivant() {
            Noeud courant = this;
            if (courant.droit != null) {
                return courant.droit.minimum();
            } else {
                Noeud ancetre = courant.parent;
                while (ancetre != null && courant == ancetre.droit) {
                    courant = ancetre;
                    ancetre = ancetre.parent;
                }
                return ancetre;
            }
        }
    }
    /**
     * Constructeur par défaut d'un ABR. Utilise l'ordre naturel des éléments.
     */
    public ABR() {
        this.racine = null;
        comparateur = (x, y) -> ((Comparable<E>) x).compareTo(y);
    }
    /**
     * Constructeur d'un ABR avec un comparateur personnalisé.
     * 
     * @param cmp Le comparateur utilisé pour trier les éléments.
     */
    public ABR(Comparator<? super E> cmp) {
        this.comparateur = cmp;
    }
    /**
     * Constructeur d'un ABR à partir d'une collection.
     * Les éléments sont ajoutés à l'arbre en respectant l'ordre du comparateur.
     * 
     * @param c La collection d'éléments à insérer dans l'arbre.
     */
    public ABR(Collection<? extends E> c) {
        this();
        ajouterTous(c);
    }
    /**
     * Retourne un itérateur pour parcourir les éléments de l'ABR dans l'ordre trié.
     * 
     * @return Un itérateur pour l'ABR.
     */
    @Override
    public Iterator<E> iterator() {
        return new IterateurABR();
    }
    /**
     * Retourne la taille de l'arbre, c'est-à-dire le nombre d'éléments présents.
     * 
     * @return La taille de l'arbre.
     */
    @Override
    public int size() {
        return taille;
    }
    /**
     * Ajoute tous les éléments d'une collection dans l'arbre.
     * 
     * @param c La collection des éléments à ajouter.
     * @return true si les éléments ont été ajoutés avec succès.
     */
    public boolean ajouterTous(Collection<? extends E> c) {
        for (E element : c) {
            ajouter(element);
        }
        return true;
    }
    /**
     * Recherche un élément dans l'arbre.
     * 
     * @param o L'élément à rechercher.
     * @return Le nœud contenant l'élément ou null s'il n'est pas trouvé.
     */
    Noeud rechercher(Object o) {
        Noeud courant = racine;
        while (courant != null && comparateur.compare(courant.cle, (E) o) != 0) {
            courant = comparateur.compare(courant.cle, (E) o) > 0 ? courant.gauche : courant.droit;
        }
        return courant;
    }
    /**
     * Supprime un élément de l'arbre.
     * 
     * @param o L'élément à supprimer.
     * @return true si l'élément a été supprimé, false sinon.
     */
    public boolean supprimer(Object o) {
        Noeud noeudASupprimer = rechercher(o);
        if (noeudASupprimer == null) {
            return false;
        } else {
            supprimer(noeudASupprimer);
            return true;
        }
    }
    /**
     * Supprime un nœud spécifique de l'arbre.
     * 
     * @param z Le nœud à supprimer.
     * @return Le successeur du nœud supprimé.
     */
    private Noeud supprimer(Noeud z) {
        Noeud remplace, enfant;
        if (z.gauche == null || z.droit == null) {
            remplace = z;
        } else {
            remplace = z.suivant();
        }
        enfant = (remplace.gauche != null) ? remplace.gauche : remplace.droit;

        if (enfant != null) {
            enfant.parent = remplace.parent;
        }
        if (remplace.parent == null) {
            racine = enfant;
        } else {
            if (remplace == remplace.parent.gauche) {
                remplace.parent.gauche = enfant;
            } else {
                remplace.parent.droit = enfant;
            }
        }
        if (remplace != z) {
            z.cle = remplace.cle;
        }
        return remplace.suivant();
    }
    /**
     * Ajoute un élément à l'arbre.
     * 
     * @param z L'élément à ajouter.
     * @return true si l'élément a été ajouté avec succès.
     */
    
    public boolean ajouter(E z) {
        Noeud courant, parent, nouveau = new Noeud(z);
        parent = null;
        courant = racine;
        while (courant != null) {
            parent = courant;
            courant = comparateur.compare(nouveau.cle, courant.cle) < 0 ? courant.gauche : courant.droit;
        }
        nouveau.parent = parent;
        if (parent == null) {
            racine = nouveau;
        } else {
            if (comparateur.compare(nouveau.cle, parent.cle) < 0)
                parent.gauche = nouveau;
            else
                parent.droit = nouveau;
        }
        nouveau.gauche = nouveau.droit = null;
        
        taille++;

        return true;
    }

    private class IterateurABR implements Iterator<E> {
        private Noeud precedent, suivant;

        public IterateurABR() {
            precedent = null;
            suivant = (racine == null) ? null : racine.minimum();
        }

        public boolean hasNext() {
            return suivant != null;
        }

        public E next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            precedent = suivant;
            suivant = suivant.suivant();
            return precedent.cle;
        }

        public void remove() {
            if (precedent == null) {
                throw new IllegalStateException();
            }
            suivant = supprimer(precedent);
            precedent = null;
        }
    }

    @Override
    public String toString() {
        StringBuffer buffer = new StringBuffer();
        toString(racine, buffer, "", maxStrLen(racine));
        return buffer.toString();
    }

    private void toString(Noeud noeud, StringBuffer buffer, String chemin, int longueurMax) {
        if (noeud == null) {
            return;
        }
        toString(noeud.droit, buffer, chemin + "D", longueurMax);
        for (int i = 0; i < chemin.length(); i++) {
            for (int j = 0; j < longueurMax + 6; j++) {
                buffer.append(' ');
            }
            char connecteur = (i == chemin.length() - 1) ? '+' : '|';
            buffer.append(connecteur);
        }
        buffer.append("-- ").append(noeud.cle.toString());
        if (noeud.gauche != null || noeud.droit != null) {
            buffer.append(" --");
            for (int j = noeud.cle.toString().length(); j < longueurMax; j++) {
                buffer.append('-');
            }
            buffer.append('|');
        }
        buffer.append("\n");
        toString(noeud.gauche, buffer, chemin + "G", longueurMax);
    }

    private int maxStrLen(Noeud noeud) {
        return noeud == null ? 0 : Math.max(noeud.cle.toString().length(),
                Math.max(maxStrLen(noeud.gauche), maxStrLen(noeud.droit)));
    }

}


