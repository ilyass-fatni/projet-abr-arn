package arn_projet;
/*
 * @author ck222951 - khalil chafik.
 */
import java.util.*;
/**
 * Classe représentant un Arbre Rouge-Noir (ARN).
 *
 * @param <E> le type des éléments stockés dans l'ARN
 */
public class ARN<E> extends AbstractCollection<E> {
	private Noeud racine;
	private Noeud sentinelle;
	private Comparator<? super E> cmp;
	 /**
     * Classe interne représentant un nœud dans l'arbre.
     */
	 private class Noeud {
	        E cle;
	        Noeud gauche;
	        Noeud droit;
	        Noeud pere;
	        String couleur; // Utilisation de String au lieu de char
	        /**
	         * Constructeur pour créer un nœud avec une clé donnée.
	         *
	         * @param cle la clé associée à ce nœud
	         */
	        Noeud(E cle) {
	            this.cle = cle;
	            this.droit = null;
	            this.gauche = null;
	            this.pere = null;
	            couleur = "Rouge";
	        }
	        /**
	         *  le nœud minimum dans le sous-arbre.
	         *
	         * @return le nœud avec la valeur minimale
	         */
	        Noeud minimum() {
	            Noeud x = this;
	            while (x.gauche != sentinelle) {
	                x = x.gauche;
	            }
	            return x;
	        }
	        /**
	         * Trouve le nœud suivant dans l'ordre infixe.
	         *
	         * @return le nœud suivant
	         */
	        Noeud suivant() {
	            if (this.droit != sentinelle) {
	                return this.droit.minimum();
	            }
	            Noeud x = this;
	            Noeud y = this.pere;
	            while (y != sentinelle && x == y.droit) {
	                x = y;
	                y = y.pere;
	            }
	            return y;
	        }

	        @Override
			public boolean equals(Object o) {
				if (this == o) return true;
				if (o == null || getClass() != o.getClass()) return false;
				Noeud noeud = (Noeud) o;
				return cle.equals(noeud.cle);
			}
		@Override
		public int hashCode() {
			return Objects.hash(cle);
		}
	}

	 /**
	     * Constructeur sans argument qui initialise l'ARN avec un comparateur par défaut.
	     */
public ARN() {
    cmp = new Comparator<E>() {
        @Override
        public int compare(E e1, E e2) {
            return ((Comparable<E>) e1).compareTo(e2);
        }
    };
    sentinelle = sentinelle();
    racine = sentinelle;
}
	/**
	 * Constructeur permettant de spécifier un comparateur personnalisé.
	 *
	 * @param cmp le comparateur utilisé pour ordonner les éléments
	 */
	
	public ARN(Comparator<? super E> cmp) {
		sentinelle =  sentinelle();
		racine = sentinelle;
		this.cmp = cmp;
	}
	/**
     * Constructeur qui initialise l'ARN avec les éléments d'une collection donnée.
     *
     * @param c la collection contenant les éléments à ajouter
     */
	
	public ARN(Collection<? extends E> c) {
	    this();
	    for (E element : c) {
	        this.add(element);
	    }
	}


	@Override
	public Iterator<E> iterator() {
		return new ARNIterator();
	}

	@Override
	public int size() {return size(racine);}

	private int size(Noeud r) {
	    return (r == sentinelle) ? 0 : size(r.gauche) + 1 + size(r.droit);
	}
	
	/**
     * Calcule la hauteur de l'arbre.
     *
     * @return la hauteur de l'arbre
     */

	public int hauteur() {
		return hauteur(racine);
	}
	 /**
     * Calcule la hauteur du sous-arbre enraciné à un nœud donné.
     *
     * @param r le nœud racine du sous-arbre
     * @return la hauteur du sous-arbre
     */
	private int hauteur(Noeud r) {
	    if (r == sentinelle || r == null) {
	        return 0;
	    }
	    int hauteurgauche = hauteur(r.gauche);
	    int hauteurdroit = hauteur(r.droit);

	    return Math.max(hauteurgauche, hauteurdroit) + 1;
	}


	@Override
	public boolean contains(Object o) {
	    return this.rechercher(o) != sentinelle;
	}


	@Override
	public boolean remove(Object o) {
	    Noeud z = this.rechercher(o);
	    if (z == sentinelle) {
	        return false; 
	    }
	    supprimer(z); 
	    return true;
	}

	 /**
     * Recherche un élément dans l'arbre.
     *
     * @param o l'élément à rechercher
     * @return le nœud contenant l'élément ou la sentinelle si non trouvé
     */

	private Noeud rechercher(Object o) {
	    Noeud x = racine;

	    while (x != sentinelle && cmp.compare(x.cle, (E) o) != 0) {
	        int comparaison = cmp.compare(x.cle, (E) o);
	        if (comparaison > 0) {
	            x = x.gauche;
	        } else {
	            x = x.droit;
	        }
	    }
	    return x;
	}
	 /**
     * Supprime un nœud de l'arbre.
     * @param z le nœud à supprimer.
     */
	private void supprimer(Noeud z) {
	    Noeud y = (z.gauche == sentinelle || z.droit == sentinelle) ? z : z.suivant();
	    Noeud x = (y.gauche != sentinelle) ? y.gauche : y.droit;

	    x.pere = y.pere;

	    if (y.pere == sentinelle) {
	        racine = x;
	    } else if (y == y.pere.gauche) {
	        y.pere.gauche = x;
	    } else {
	        y.pere.droit = x;
	    }

	    if (y != z) {
	        z.cle = y.cle; // Copier la clé de y vers z si y est le successeur
	    }

	    if ("Noir".equals(y.couleur)) {
	        supprimerCorrection(x);
	    }
	}
	 /**
     * on corrige les propriétés de l'arbre rouge-noir après une suppression.
     * @param x le nœud sur lequel les corrections doivent être appliquées.
     */
	private void supprimerCorrection(Noeud x) {
	    while (x != racine && "Noir".equals(x.couleur)) {
	        if (x == x.pere.gauche) {
	            Noeud w = x.pere.droit;
	            if ("Rouge".equals(w.couleur)) {
	                w.couleur = "Noir";
	                x.pere.couleur = "Rouge";
	                rotationGauche(x.pere);
	                w = x.pere.droit;
	            }
	            if ("Noir".equals(w.gauche.couleur) && "Noir".equals(w.droit.couleur)) {
	                w.couleur = "Rouge";
	                x = x.pere;
	            } else {
	                if ("Noir".equals(w.droit.couleur)) {
	                    w.gauche.couleur = "Noir";
	                    w.couleur = "Rouge";
	                    rotationDroite(w);
	                    w = x.pere.droit;
	                }
	                w.couleur = x.pere.couleur;
	                x.pere.couleur = "Noir";
	                w.droit.couleur = "Noir";
	                rotationGauche(x.pere);
	                x = racine;
	            }
	        } else {
	            Noeud w = x.pere.gauche;
	            if ("Rouge".equals(w.couleur)) {
	                w.couleur = "Noir";
	                x.pere.couleur = "Rouge";
	                rotationDroite(x.pere);
	                w = x.pere.gauche;
	            }
	            if ("Noir".equals(w.gauche.couleur) && "Noir".equals(w.droit.couleur)) {
	                w.couleur = "Rouge";
	                x = x.pere;
	            } else {
	                if ("Noir".equals(w.gauche.couleur)) {
	                    w.droit.couleur = "Noir";
	                    w.couleur = "Rouge";
	                    rotationGauche(w);
	                    w = x.pere.gauche;
	                }
	                w.couleur = x.pere.couleur;
	                x.pere.couleur = "Noir";
	                w.gauche.couleur = "Noir";
	                rotationDroite(x.pere);
	                x = racine;
	            }
	        }
	    }
	    x.couleur = "Noir";
	}
	 /**
     * Crée un nœud sentinelle pour l'arbre rouge-noir.
     * @return un nœud sentinelle noir.
     */

	private Noeud sentinelle() {
	    Noeud s = new Noeud(null);
	    s.pere = s.gauche = s.droit = s;
	    s.couleur = "Noir";
	    return s;
	}

	 /**
     * on ajoute un élément à l'arbre rouge-noir.
     * @param e l'élément à ajouter.
     * @return true si l'élément est ajouté avec succès, false sinon.
     */
	@Override
	public boolean add(E e) {
	    if (e == null) return false;
	    Noeud t = this.rechercher(e);
	    if (t.cle == e) {
	        return false;
	    }
	    
	    Noeud z = new Noeud(e);
	    Noeud y = sentinelle;
	    Noeud x = racine;
	    
	    while (x != sentinelle) {
	        y = x;
	        x = (this.cmp.compare(z.cle, x.cle) < 0) ? x.gauche : x.droit;
	    }
	    
	    z.pere = y;
	    
	    if (y == sentinelle) {
	        z.couleur = "Noir";
	        racine = z;
	    } else {
	        if (this.cmp.compare(z.cle, y.cle) < 0) {
	            y.gauche = z;
	        } else {
	            y.droit = z;
	        }
	    }
	    
	    z.gauche = z.droit = sentinelle;
	    z.couleur = "Rouge";
	    ajouterCorrection(z);
	    return true;
	}

	 /**
     * on corrige les propriétés de l'arbre rouge-noir après une insertion.
     * @param z le nœud inséré.
     */

	private void ajouterCorrection(Noeud z) {
	    Noeud y;
	    while ("Rouge".equals(z.pere.couleur)) {
	        if (z.pere == z.pere.pere.gauche) {
	            y = z.pere.pere.droit; // l'oncle de z
	            if ("Rouge".equals(y.couleur)) {
	                // cas 1
	                z.pere.couleur = "Noir";
	                y.couleur = "Noir";
	                z.pere.pere.couleur = "Rouge";
	                z = z.pere.pere;
	            } else {
	                if (z == z.pere.droit) {
	                    // cas 2
	                    z = z.pere;
	                    rotationGauche(z);
	                }
	                // cas 3
	                z.pere.couleur = "Noir";
	                z.pere.pere.couleur = "Rouge";
	                rotationDroite(z.pere.pere);
	            }
	        } else {
	            y = z.pere.pere.gauche; // l'oncle de z
	            if ("Rouge".equals(y.couleur)) {
	                // cas 1
	                z.pere.couleur = "Noir";
	                y.couleur = "Noir";
	                z.pere.pere.couleur = "Rouge";
	                z = z.pere.pere;
	            } else {
	                if (z == z.pere.gauche) {
	                    // cas 2
	                    z = z.pere;
	                    rotationDroite(z);
	                }
	                // cas 3
	                z.pere.couleur = "Noir";
	                z.pere.pere.couleur = "Rouge";
	                rotationGauche(z.pere.pere);
	            }
	        }
	    }
	    racine.couleur = "Noir";
	}

	 /**
     *on effectue une rotation à gauche sur un nœud donné.
     * @param x le nœud autour duquel la rotation est effectuée.
     */
	private void rotationGauche(Noeud x) {
	    Noeud y = x.droit;
	    x.droit = y.gauche;
	    if (y.gauche != sentinelle) {
	        y.gauche.pere = x;
	    }
	    y.pere = x.pere;

	    if (x.pere == sentinelle) {
	        racine = y;
	    } else if (x == x.pere.gauche) {
	        x.pere.gauche = y;
	    } else {
	        x.pere.droit = y;
	    }
	    y.gauche = x;
	    x.pere = y;
	}
	 /**
     * on effectue une rotation à droite sur un nœud donné.
     * @param x le nœud autour duquel la rotation est effectuée.
     */

	private void rotationDroite(Noeud x) {
	    Noeud y = x.gauche;
	    x.gauche = y.droit;
	    if (y.droit != sentinelle) {
	        y.droit.pere = x;
	    }
	    y.pere = x.pere;
	    if (x.pere == sentinelle) {
	        racine = y;
	    } else if (x == x.pere.droit) {
	        x.pere.droit = y;
	    } else {
	        x.pere.gauche = y;
	    }
	    y.droit = x;
	    x.pere = y;
	}


	@Override
	public boolean addAll(Collection<? extends E> c) {
	    for (E element : c) {
	        this.add(element);
	    }
	    return true;
	}
	 /**
     * Implémente un itérateur pour l'arbre rouge-noir.
     */

	private class ARNIterator implements Iterator<E> {
	    Noeud courant;
	    Noeud suivant;

	    public ARNIterator() {
	        this.courant = ARN.this.sentinelle;
	        this.suivant = ARN.this.racine.minimum();
	    }

	    @Override
	    public boolean hasNext() {
	        return suivant != ARN.this.sentinelle;
	    }

	    @Override
	    public E next() {
	        if (!hasNext()) {
	            throw new NoSuchElementException();
	        }
	        courant = suivant;
	        suivant = suivant.suivant();
	        return courant.cle;
	    }

	    @Override
	    public void remove() {
	        if (courant == ARN.this.sentinelle) {
	            throw new IllegalStateException();
	        }
	        ARN.this.supprimer(courant);
	        courant = ARN.this.sentinelle;
	    }
	}

	// Pour un "joli" affichage

	@Override
	public String toString() {
		StringBuffer buf = new StringBuffer();
		toString(racine, buf, "", maxStrLen(racine));
		return buf.toString();
	}

	private void toString(Noeud x, StringBuffer buf, String path, int len) {
		if (x == sentinelle)
			return;
		toString(x.droit, buf, path + "D", len);
		for (int i = 0; i < path.length(); i++) {
			for (int j = 0; j < len + 6; j++)
				buf.append(' ');
			char c = ' ';
			if (i == path.length() - 1)
				c = '+';
			else if (path.charAt(i) != path.charAt(i + 1))
				c = '|';
			buf.append(c);
		}
		if ("Rouge".equals(x.couleur)) {
			buf.append("-- " + "\u001B[31m" + x.cle.toString() + "\u001B[0m");
		} else {
			buf.append("-- " + x.cle.toString());
		}
		if (x.gauche != sentinelle || x.droit != sentinelle) {
			buf.append(" --");
			for (int j = x.cle.toString().length(); j < len; j++)
				buf.append('-');
			buf.append('|');
		}
		buf.append("\n");
		toString(x.gauche, buf, path + "G", len);
	}

	private int maxStrLen(Noeud x) {
		return x == sentinelle ? 0 : Math.max(x.cle.toString().length(),
			Math.max(maxStrLen(x.gauche), maxStrLen(x.droit)));
	}

}