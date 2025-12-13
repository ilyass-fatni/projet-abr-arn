package abr_projet;

/*
    @authors 
        MESTI Mohamed
        FATNI Ilyass
*/

import java.util.Random;

public class ABRExecutionTime {

    public static void main(String[] args) {

        int[] tailles = {5000, 10000, 20000, 100000};
        int intervalle = 1000000; // Grande plage pour éviter trop de doublons
        Random rd = new Random();

        for (int taille : tailles) {

            System.out.println("\n==================== TEST POUR N = " + taille + " ====================\n");

            // ----------------------------
            //         CAS ALEATOIRE
            // ----------------------------
            System.out.println("---- Insertion et Recherche dans ABR (Cas Aléatoire) ----");

            ABR<Integer> abr = new ABR<>();
            int[] tabCles = new int[taille];

            // Génération des clés aléatoires
            for (int i = 0; i < taille; i++) {
                tabCles[i] = rd.nextInt(intervalle);
            }

            // --- Insertion ---
            long debutInsertion = System.currentTimeMillis();

            for (int cle : tabCles) {
                abr.add(cle);
            }

            long finInsertion = System.currentTimeMillis();
            long tempsInsertion = finInsertion - debutInsertion;

            System.out.println("Durée de construction (insertion aléatoire) : " + tempsInsertion + " ms");


            // --- Préparation des clés pour la recherche ---
            int n = taille / 2;
            int[] clesRecherche = new int[n * 2];

            for (int i = 0; i < n; i++) {
                clesRecherche[i] = tabCles[rd.nextInt(taille)];
                clesRecherche[n + i] = intervalle + rd.nextInt(intervalle);
            }

            // --- Recherche ---
            long debutRecherche = System.currentTimeMillis();

            for (int cle : clesRecherche) {
                abr.contains(cle);
            }

            long finRecherche = System.currentTimeMillis();
            long tempsRecherche = finRecherche - debutRecherche;

            System.out.println("Durée totale de recherche : " + tempsRecherche + " ms");
            System.out.println("Durée moyenne par clé : " + (double) tempsRecherche / (n * 2) + " ms");

            System.out.println("----------------------------------------------------------");


            // ----------------------------
            //      CAS DEFAVORABLE
            // ----------------------------
            System.out.println("---- Insertion et Recherche dans ABR (Cas Ordonné - Défavorable) ----");

            ABR<Integer> abrDefavorable = new ABR<>();

            long debutInsertionDefavorable = System.currentTimeMillis();

            for (int i = 0; i < taille; i++) {
                abrDefavorable.add(i);
            }

            long finInsertionDefavorable = System.currentTimeMillis();
            long tempsInsertionDefavorable = finInsertionDefavorable - debutInsertionDefavorable;

            System.out.println("Durée de construction (insertion ordonnée) : " + tempsInsertionDefavorable + " ms");

            long debutRechercheDefavorable = System.currentTimeMillis();

            for (int cle : clesRecherche) {
                abrDefavorable.contains(cle);
            }

            long finRechercheDefavorable = System.currentTimeMillis();
            long tempsRechercheDefavorable = finRechercheDefavorable - debutRechercheDefavorable;

            System.out.println("Durée totale de recherche : " + tempsRechercheDefavorable + " ms");
            System.out.println("Durée moyenne par clé : " + (double) tempsRechercheDefavorable / (n * 2) + " ms");

            System.out.println("=====================================================================");
        }
    }
}
