package arn_projet;
/*
 * @author ck222951 - khalil chafik.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class ARNExecutionTime {
	public static void main(String[] args) {
		
        int taille =5000; // Taille des clés à insérer
        int intervalle = 10000; // Intervalle pour les clés aléatoires
        Random rd = new Random();

        System.out.println("-----------------------------------Insertion Aléatoire----------------------------------");

        ARN<Integer> arn = new ARN<>();
        ARN<Integer> arn2 = new ARN<>();
        int[] tabCles = new int[taille];

        // Génération aléatoire des clés et ajout dans le tableau
        for (int i = 0; i < taille; i++) {
            tabCles[i] = rd.nextInt(intervalle);
        }

        // Mesure du temps pour l'insertion aléatoire
        long debutAleatoire = System.currentTimeMillis();

        for (int cle : tabCles) {
            arn.add(cle);
        }

        long finAleatoire = System.currentTimeMillis();
        long tempsInsertionAleatoire = finAleatoire - debutAleatoire;
        System.out.println("Durée de construction (insertion aléatoire): " + tempsInsertionAleatoire + " ms");

        // Mesure du temps de recherche sur l'arbre avec clés aléatoires
        long debutRechercheAleatoire = System.currentTimeMillis();

        for (int i = 0; i < taille * 2; i++) {
            arn.contains(i);
        }

        long finRechercheAleatoire = System.currentTimeMillis();
        long tempsRechercheAleatoire = finRechercheAleatoire - debutRechercheAleatoire;
        System.out.println("Durée totale de recherche (aléatoire): " + tempsRechercheAleatoire + " ms");
        System.out.println("Durée moyenne de recherche par clé: " + (double) tempsRechercheAleatoire / tabCles.length + " ms");

        System.out.println("---------------------------------Insertion Ordonnée-------------------------------------");

        // Mesure du temps pour l'insertion ordonnée
        long debutOrdonnee = System.currentTimeMillis();

        for (int i = 0; i < taille; i++) {
            arn2.add(i);
        }

        long finOrdonnee = System.currentTimeMillis();
        long tempsInsertionOrdonnee = finOrdonnee - debutOrdonnee;
        System.out.println("Durée de construction (insertion ordonnée): " + tempsInsertionOrdonnee + " ms");

        // Mesure du temps de recherche sur l'arbre avec clés ordonnées
        long debutRechercheOrdonnee = System.currentTimeMillis();

        for (int i = 0; i < taille * 2; i++) {
            arn2.contains(i);
        }

        long finRechercheOrdonnee = System.currentTimeMillis();
        long tempsRechercheOrdonnee = finRechercheOrdonnee - debutRechercheOrdonnee;
        System.out.println("Durée totale de recherche (ordonnée): " + tempsRechercheOrdonnee + " ms");
        System.out.println("Durée moyenne de recherche par clé: " + (double) tempsRechercheOrdonnee / tabCles.length + " ms");

    	System.out.println("------------------------test pour mieux voir l'affichage des arbres----------------------------------");
    
    	System.out.println("Ajout et suppression:");
    	ARN<Integer> arn3 = new ARN<>();

    	arn3.add(34);
    	arn3.add(56);
    	arn3.add(76);
    	arn3.add(22);
    	arn3.add(0);
    	arn3.add(80);
    	arn3.add(79);
    	arn3.add(135);
    	// Ajout de deux fois la même clé
    	arn3.add(56);

    	// Affichage après les ajouts
    	System.out.println(arn3);

    	// Suppression du noeud 80
    	arn3.remove(80);
    	System.out.println("Suppression du noeud 80 : ");
    	System.out.println(arn3);

    	// Suppression de la feuille 135
    	arn3.remove(135);
    	System.out.println("Suppression de la feuille 135 : ");
    	System.out.println(arn3);

    	// Suppression de la clé inexistante 3
    	arn.remove(3);
    	System.out.println("Suppression de la clé inexistante 3 : ");
    	System.out.println(arn3);

    	// Vérification de la présence de certains noeuds
    	if(arn3.contains(79)) {
    	    System.out.println("Noeud 79 trouvé");
    	} else {
    	    System.out.println("Noeud 79 non trouvé");
    	}
    	if(arn3.contains(56)) {
    	    System.out.println("Racine 56 trouvée");
    	} else {
    	    System.out.println("Racine 56 non trouvée");
    	}
    	if(arn3.contains(3)) {
    	    System.out.println("Noeud 3 présent");
    	} else {
    	    System.out.println("Noeud 3 absent");
    	}
    	
    	System.out.println("Création d'un arbre à partir d'une liste:");
    	ArrayList<Integer> liste = new ArrayList<>();
    	liste.add(6);
    	liste.add(9);
    	liste.add(3);
    	liste.add(10);
    	liste.add(-23);
    	liste.add(-32);
    	liste.add(0);
    	liste.add(2);
    	liste.add(999);
    	liste.add(-94);
    	liste.add(50);
    	liste.add(55);

    	ARN<Integer> arn4 = new ARN<>(liste);
    	System.out.println("taille : " + arn4.size());
    	System.out.println("hauteur : " + arn4.hauteur());
    	System.out.println(arn4);
    	// test de l'iterateur
    	System.out.println("test d'itérateur :");
    	ARN<Integer> arn5 = new ARN<>();
    	arn5.add(11);
    	arn5.add(12);
    	arn5.add(23);
    	arn5.add(24);
    	arn5.add(35);
    	arn5.add(62);
    	arn5.add(72);
    	arn5.add(81);
    	arn5.add(92);
    	arn5.add(10);
    	System.out.println(arn5);

    	Iterator<Integer> it = arn5.iterator();
    	int cle;
    	if(it.hasNext()) {
    	    cle = it.next();
    	    System.out.println("Suppression de la première valeur de l'itérateur : " + cle);
    	    it.remove();
    	}

    	while (it.hasNext()) {
    	    cle = it.next();
    	    System.out.println("Clé renvoyée par l'itérateur : " + cle);
    	}
    	System.out.println(arn5);
    	System.out.println("taille : " + arn5.size());
    	System.out.println("hauteur de l'arbre : " + arn5.hauteur());
}
	
}
