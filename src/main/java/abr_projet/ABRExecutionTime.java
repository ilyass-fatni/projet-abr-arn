package abr_projet;

/*
    @authors MESTI Mohamed
             FATNI Ilyass
*/

import java.util.Random;

public class ABRExecutionTime {

    public static void main(String[] args) {

        int taille = 5000;       // Nombre total de clés à insérer
        int intervalle = 10000;  // Intervalle pour les valeurs aléatoires
        Random rd = new Random();

        System.out.println("--------------------Insertion et Recherche dans ABR (Cas Aléatoire)--------------------");

        ABR<Integer> abr = new ABR<>();
        int[] tabCles = new int[taille];

        // Génération des clés aléatoires
        for (int i = 0; i < taille; i++) {
            tabCles[i] = rd.nextInt(intervalle);
        }

        // Insertion aléatoire dans l’ABR
        long debutInsertion = System.currentTimeMillis();

        for (int cle : tabCles) {
            abr.add(cle);   // add() dans le nouveau ABR
        }

        long finInsertion = System.currentTimeMillis();
        long tempsInsertion = finInsertion - debutInsertion;

        System.out.println("Durée de construction (insertion aléatoire) : " + tempsInsertion + " ms");


        // --- Préparation des clés pour la recherche ---

        int n = taille / 2;
        int[] clesRecherche = new int[n * 2];

        for (int i = 0; i < n; i++) {
            clesRecherche[i] = tabCles[rd.nextInt(taille)];            // clés présentes
            clesRecherche[n + i] = intervalle + rd.nextInt(intervalle); // clés absentes
        }


        // --- Recherche aléatoire ---

        long debutRecherche = System.currentTimeMillis();

        for (int cle : clesRecherche) {
            abr.contains(cle);   // contains() fonctionne car ABR hérite de AbstractCollection
        }

        long finRecherche = System.currentTimeMillis();
        long tempsRecherche = finRecherche - debutRecherche;

        System.out.println("Durée totale de recherche : " + tempsRecherche + " ms");
        System.out.println("Durée moyenne par clé : " + (double) tempsRecherche / (n * 2) + " ms");

        System.out.println("-----------------------------------------------------------------------");


        // ----------------------------
        //   Cas défavorable : ordre croissant
        // ----------------------------

        System.out.println("--------------------Insertion et Recherche dans ABR (Cas Défavorable - Ordre Croissant)--------------------");

        ABR<Integer> abrDefavorable = new ABR<>();

        long debutInsertionDefavorable = System.currentTimeMillis();

        for (int i = 0; i < taille; i++) {
            abrDefavorable.add(i);   // insertion dans l'ordre croissant
        }

        long finInsertionDefavorable = System.currentTimeMillis();
        long tempsInsertionDefavorable = finInsertionDefavorable - debutInsertionDefavorable;

        System.out.println("Durée de construction (insertion ordonnée) : " + tempsInsertionDefavorable + " ms");


        // Recherche dans l’arbre défavorable

        long debutRechercheDefavorable = System.currentTimeMillis();

        for (int cle : clesRecherche) {
            abrDefavorable.contains(cle);
        }

        long finRechercheDefavorable = System.currentTimeMillis();
        long tempsRechercheDefavorable = finRechercheDefavorable - debutRechercheDefavorable;

        System.out.println("Durée totale de recherche : " + tempsRechercheDefavorable + " ms");
        System.out.println("Durée moyenne par clé : " + (double) tempsRechercheDefavorable / (n * 2) + " ms");
    }
}
