package arn_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class ARNExecutionTime {

    public static void main(String[] args) {

        int taille = 5000; // Taille des clés à insérer
        int intervalle = 10000; // Intervalle pour les clés aléatoires
        Random rd = new Random();

        System.out.println("-----------------------------------Insertion Aléatoire----------------------------------");

        ARN<Integer> arnAleatoire = new ARN<>();
        ARN<Integer> arnOrdonnee = new ARN<>();
        int[] tabCles = new int[taille];

        // Génération aléatoire des clés
        for (int i = 0; i < taille; i++) {
            tabCles[i] = rd.nextInt(intervalle);
        }

        // Insertion aléatoire et mesure du temps
        long debutInsertionAleatoire = System.currentTimeMillis();
        for (int cle : tabCles) {
            arnAleatoire.add(cle);
        }
        long finInsertionAleatoire = System.currentTimeMillis();
        System.out.println("Durée de construction (insertion aléatoire): " + (finInsertionAleatoire - debutInsertionAleatoire) + " ms");

        // Recherche des clés et mesure du temps
        long debutRechercheAleatoire = System.currentTimeMillis();
        for (int i = 0; i < taille * 2; i++) {
            arnAleatoire.contains(i);
        }
        long finRechercheAleatoire = System.currentTimeMillis();
        System.out.println("Durée totale de recherche (aléatoire): " + (finRechercheAleatoire - debutRechercheAleatoire) + " ms");
        System.out.println("Durée moyenne de recherche par clé: " + (double) (finRechercheAleatoire - debutRechercheAleatoire) / tabCles.length + " ms");

        System.out.println("---------------------------------Insertion Ordonnée-------------------------------------");

        // Insertion ordonnée et mesure du temps
        long debutInsertionOrdonnee = System.currentTimeMillis();
        for (int i = 0; i < taille; i++) {
            arnOrdonnee.add(i);
        }
        long finInsertionOrdonnee = System.currentTimeMillis();
        System.out.println("Durée de construction (insertion ordonnée): " + (finInsertionOrdonnee - debutInsertionOrdonnee) + " ms");

        // Recherche des clés ordonnées
        long debutRechercheOrdonnee = System.currentTimeMillis();
        for (int i = 0; i < taille * 2; i++) {
            arnOrdonnee.contains(i);
        }
        long finRechercheOrdonnee = System.currentTimeMillis();
        System.out.println("Durée totale de recherche (ordonnée): " + (finRechercheOrdonnee - debutRechercheOrdonnee) + " ms");
        System.out.println("Durée moyenne de recherche par clé: " + (double) (finRechercheOrdonnee - debutRechercheOrdonnee) / tabCles.length + " ms");

        System.out.println("------------------------Test affichage et opérations----------------------------------");

        ARN<Integer> arnTest = new ARN<>();
        arnTest.add(34);
        arnTest.add(56);
        arnTest.add(76);
        arnTest.add(22);
        arnTest.add(0);
        arnTest.add(80);
        arnTest.add(79);
        arnTest.add(135);
        arnTest.add(56); // tentative ajout doublon

        System.out.println("Après ajout :");
        System.out.println(arnTest);

        // Suppressions
        arnTest.remove(80);
        System.out.println("Après suppression du noeud 80 :");
        System.out.println(arnTest);

        arnTest.remove(135);
        System.out.println("Après suppression de la feuille 135 :");
        System.out.println(arnTest);

        arnTest.remove(3); // clé inexistante
        System.out.println("Après tentative de suppression de 3 :");
        System.out.println(arnTest);

        // Vérification de présence
        System.out.println("Noeud 79 " + (arnTest.contains(79) ? "trouvé" : "non trouvé"));
        System.out.println("Racine 56 " + (arnTest.contains(56) ? "trouvée" : "non trouvée"));
        System.out.println("Noeud 3 " + (arnTest.contains(3) ? "présent" : "absent"));

        System.out.println("------------------------Création d'un arbre depuis liste----------------------------------");

        ArrayList<Integer> liste = new ArrayList<>();
        liste.add(6); liste.add(9); liste.add(3); liste.add(10); liste.add(-23); liste.add(-32);
        liste.add(0); liste.add(2); liste.add(999); liste.add(-94); liste.add(50); liste.add(55);

        ARN<Integer> arnListe = new ARN<>(liste);
        System.out.println("Taille : " + arnListe.size());
        System.out.println("Hauteur : " + arnListe.hauteur());
        System.out.println(arnListe);

        System.out.println("------------------------Test itérateur----------------------------------");
        ARN<Integer> arnIter = new ARN<>();
        arnIter.add(11); arnIter.add(12); arnIter.add(23); arnIter.add(24); arnIter.add(35);
        arnIter.add(62); arnIter.add(72); arnIter.add(81); arnIter.add(92); arnIter.add(10);
        System.out.println(arnIter);

        Iterator<Integer> it = arnIter.iterator();
        if (it.hasNext()) {
            int cle = it.next();
            System.out.println("Suppression de la première valeur de l'itérateur : " + cle);
            it.remove();
        }

        while (it.hasNext()) {
            int cle = it.next();
            System.out.println("Clé renvoyée par l'itérateur : " + cle);
        }

        System.out.println(arnIter);
        System.out.println("Taille : " + arnIter.size());
        System.out.println("Hauteur de l'arbre : " + arnIter.hauteur());
    }
}
