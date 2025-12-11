package arn_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/

import java.util.*;

/*
 * Classe représentant un Arbre Rouge-Noir (ARN)
 * Les nœuds utilisent NodeARN.java
 */
public class ARN<E> extends AbstractCollection<E> {
    private NodeARN<E> racine;
    private NodeARN<E> sentinelle;
    private Comparator<? super E> comparateur;

    public ARN() {
        comparateur = (x, y) -> ((Comparable<E>) x).compareTo(y);
        sentinelle = creerSentinelle();
        racine = sentinelle;
    }

    public ARN(Comparator<? super E> cmp) {
        comparateur = cmp;
        sentinelle = creerSentinelle();
        racine = sentinelle;
    }

    public ARN(Collection<? extends E> c) {
        this();
        this.addAll(c);
    }

    private NodeARN<E> creerSentinelle() {
        NodeARN<E> s = new NodeARN<>(null);
        s.parent = s.gauche = s.droit = s;
        s.couleur = "Noir";
        return s;
    }

    @Override
    public Iterator<E> iterator() {
        return new ARNIterator();
    }

    @Override
    public int size() {
        return compterTaille(racine);
    }

    private int compterTaille(NodeARN<E> r) {
        if (r == sentinelle) return 0;
        return 1 + compterTaille(r.gauche) + compterTaille(r.droit);
    }

    @Override
    public boolean contains(Object o) {
        return rechercher(o) != sentinelle;
    }

    @Override
    public boolean remove(Object o) {
        NodeARN<E> z = rechercher(o);
        if (z == sentinelle) return false;
        supprimer(z);
        return true;
    }

    @Override
    public boolean add(E e) {
        if (e == null) return false;

        NodeARN<E> z = new NodeARN<>(e);
        NodeARN<E> y = sentinelle;
        NodeARN<E> x = racine;

        while (x != sentinelle) {
            y = x;
            x = (comparateur.compare(z.cle, x.cle) < 0) ? x.gauche : x.droit;
        }

        z.parent = y;
        if (y == sentinelle) {
            racine = z;
        } else if (comparateur.compare(z.cle, y.cle) < 0) {
            y.gauche = z;
        } else {
            y.droit = z;
        }

        z.gauche = z.droit = sentinelle;
        z.couleur = "Rouge";

        correctionInsertion(z);
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        for (E element : c) {
            add(element);
        }
        return true;
    }


	public int hauteur() {
		return hauteur(racine);
	}

	private int hauteur(NodeARN<E> n) {
		if (n == sentinelle || n == null) return 0;
		int hg = hauteur(n.gauche);
		int hd = hauteur(n.droit);
		return Math.max(hg, hd) + 1;
	}


    private NodeARN<E> rechercher(Object o) {
        NodeARN<E> x = racine;
        while (x != sentinelle && comparateur.compare(x.cle, (E) o) != 0) {
            x = (comparateur.compare((E) o, x.cle) < 0) ? x.gauche : x.droit;
        }
        return x;
    }

    private void supprimer(NodeARN<E> z) {
        NodeARN<E> y = (z.gauche == sentinelle || z.droit == sentinelle) ? z : z.suivant(sentinelle);
        NodeARN<E> x = (y.gauche != sentinelle) ? y.gauche : y.droit;

        x.parent = y.parent;

        if (y.parent == sentinelle) {
            racine = x;
        } else if (y == y.parent.gauche) {
            y.parent.gauche = x;
        } else {
            y.parent.droit = x;
        }

        if (!y.couleur.equals("Rouge")) {
            correctionSuppression(x);
        }

        if (y != z) {
            z.cle = y.cle;
        }
    }

    private void correctionInsertion(NodeARN<E> z) {
        NodeARN<E> y;
        while ("Rouge".equals(z.parent.couleur)) {
            if (z.parent == z.parent.parent.gauche) {
                y = z.parent.parent.droit;
                if ("Rouge".equals(y.couleur)) {
                    z.parent.couleur = "Noir";
                    y.couleur = "Noir";
                    z.parent.parent.couleur = "Rouge";
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.droit) {
                        z = z.parent;
                        rotationGauche(z);
                    }
                    z.parent.couleur = "Noir";
                    z.parent.parent.couleur = "Rouge";
                    rotationDroite(z.parent.parent);
                }
            } else {
                y = z.parent.parent.gauche;
                if ("Rouge".equals(y.couleur)) {
                    z.parent.couleur = "Noir";
                    y.couleur = "Noir";
                    z.parent.parent.couleur = "Rouge";
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.gauche) {
                        z = z.parent;
                        rotationDroite(z);
                    }
                    z.parent.couleur = "Noir";
                    z.parent.parent.couleur = "Rouge";
                    rotationGauche(z.parent.parent);
                }
            }
        }
        racine.couleur = "Noir";
    }

    private void correctionSuppression(NodeARN<E> x) {
        while (x != racine && "Noir".equals(x.couleur)) {
            NodeARN<E> w;
            if (x == x.parent.gauche) {
                w = x.parent.droit;
                if ("Rouge".equals(w.couleur)) {
                    w.couleur = "Noir";
                    x.parent.couleur = "Rouge";
                    rotationGauche(x.parent);
                    w = x.parent.droit;
                }
                if ("Noir".equals(w.gauche.couleur) && "Noir".equals(w.droit.couleur)) {
                    w.couleur = "Rouge";
                    x = x.parent;
                } else {
                    if ("Noir".equals(w.droit.couleur)) {
                        w.gauche.couleur = "Noir";
                        w.couleur = "Rouge";
                        rotationDroite(w);
                        w = x.parent.droit;
                    }
                    w.couleur = x.parent.couleur;
                    x.parent.couleur = "Noir";
                    w.droit.couleur = "Noir";
                    rotationGauche(x.parent);
                    x = racine;
                }
            } else {
                w = x.parent.gauche;
                if ("Rouge".equals(w.couleur)) {
                    w.couleur = "Noir";
                    x.parent.couleur = "Rouge";
                    rotationDroite(x.parent);
                    w = x.parent.gauche;
                }
                if ("Noir".equals(w.gauche.couleur) && "Noir".equals(w.droit.couleur)) {
                    w.couleur = "Rouge";
                    x = x.parent;
                } else {
                    if ("Noir".equals(w.gauche.couleur)) {
                        w.droit.couleur = "Noir";
                        w.couleur = "Rouge";
                        rotationGauche(w);
                        w = x.parent.gauche;
                    }
                    w.couleur = x.parent.couleur;
                    x.parent.couleur = "Noir";
                    w.gauche.couleur = "Noir";
                    rotationDroite(x.parent);
                    x = racine;
                }
            }
        }
        x.couleur = "Noir";
    }

    private void rotationGauche(NodeARN<E> x) {
        NodeARN<E> y = x.droit;
        x.droit = y.gauche;
        if (y.gauche != sentinelle) y.gauche.parent = x;
        y.parent = x.parent;
        if (x.parent == sentinelle) racine = y;
        else if (x == x.parent.gauche) x.parent.gauche = y;
        else x.parent.droit = y;
        y.gauche = x;
        x.parent = y;
    }

    private void rotationDroite(NodeARN<E> x) {
        NodeARN<E> y = x.gauche;
        x.gauche = y.droit;
        if (y.droit != sentinelle) y.droit.parent = x;
        y.parent = x.parent;
        if (x.parent == sentinelle) racine = y;
        else if (x == x.parent.droit) x.parent.droit = y;
        else x.parent.gauche = y;
        y.droit = x;
        x.parent = y;
    }

    private class ARNIterator implements Iterator<E> {
        NodeARN<E> courant = sentinelle;
        NodeARN<E> suivant = (racine == sentinelle) ? sentinelle : racine.minimum(sentinelle);

        @Override
        public boolean hasNext() {
            return suivant != sentinelle;
        }

        @Override
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            courant = suivant;
            suivant = suivant.suivant(sentinelle);
            return courant.cle;
        }

        @Override
        public void remove() {
            if (courant == sentinelle) throw new IllegalStateException();
            ARN.this.supprimer(courant);
            courant = sentinelle;
        }
    }

    @Override
    public String toString() {
        StringBuffer buf = new StringBuffer();
        afficher(racine, buf, "", maxLongueur(racine));
        return buf.toString();
    }

    private void afficher(NodeARN<E> x, StringBuffer buf, String chemin, int len) {
        if (x == sentinelle) return;
        afficher(x.droit, buf, chemin + "D", len);
        for (int i = 0; i < chemin.length(); i++) {
            for (int j = 0; j < len + 6; j++) buf.append(' ');
            char c = (i == chemin.length() - 1) ? '+' : '|';
            buf.append(c);
        }
        buf.append("-- ").append(x.couleur.equals("Rouge") ? "\u001B[31m" + x.cle + "\u001B[0m" : x.cle);
        if (x.gauche != sentinelle || x.droit != sentinelle) {
            buf.append(" --");
            for (int j = x.cle.toString().length(); j < len; j++) buf.append('-');
            buf.append('|');
        }
        buf.append("\n");
        afficher(x.gauche, buf, chemin + "G", len);
    }

    private int maxLongueur(NodeARN<E> x) {
        if (x == sentinelle) return 0;
        return Math.max(x.cle.toString().length(), Math.max(maxLongueur(x.gauche), maxLongueur(x.droit)));
    }
}
