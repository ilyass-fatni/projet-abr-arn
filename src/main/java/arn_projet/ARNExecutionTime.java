package arn_projet;

/*
    @authors 
        MESTI Mohamed
        FATNI Ilyass
*/

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class ARNExecutionTime {

    public static void main(String[] args) {

        int[] tailles = {5000, 10000, 20000, 100000};
        int intervalle = 1000000; // Plage des clés aléatoires
        Random rd = new Random();

        for (int taille : tailles) {

            System.out.println("\n==================== TEST POUR N = " + taille + " ====================\n");

            // ----------------------------
            //         CAS ALEATOIRE
            // ----------------------------
            System.out.println("---- Insertion et Recherche dans ARN (Cas Aléatoire) ----");

            ARN<Integer> arnAleatoire = new ARN<>();
            int[] tabCles = new int[taille];

            // Génération des clés aléatoires
            for (int i = 0; i < taille; i++) {
                tabCles[i] = rd.nextInt(intervalle);
            }

            // --- Insertion ---
            long debutInsertion = System.currentTimeMillis();
            for (int cle : tabCles) {
                arnAleatoire.add(cle);
            }
            long finInsertion = System.currentTimeMillis();
            System.out.println("Durée de construction (insertion aléatoire) : " + (finInsertion - debutInsertion) + " ms");

            // --- Préparation des clés pour la recherche ---
            int n = taille / 2;
            int[] clesRecherche = new int[n * 2];
            for (int i = 0; i < n; i++) {
                clesRecherche[i] = tabCles[rd.nextInt(taille)];          // clés présentes
                clesRecherche[n + i] = intervalle + rd.nextInt(intervalle); // clés absentes
            }

            // --- Recherche ---
            long debutRecherche = System.currentTimeMillis();
            for (int cle : clesRecherche) {
                arnAleatoire.contains(cle);
            }
            long finRecherche = System.currentTimeMillis();
            System.out.println("Durée totale de recherche : " + (finRecherche - debutRecherche) + " ms");
            System.out.println("Durée moyenne par clé : " + (double)(finRecherche - debutRecherche) / clesRecherche.length + " ms");

            System.out.println("----------------------------------------------------------");

            // ----------------------------
            //      CAS DEFAVORABLE
            // ----------------------------
            System.out.println("---- Insertion et Recherche dans ARN (Cas Ordonné - Défavorable) ----");

            ARN<Integer> arnOrdonnee = new ARN<>();

            long debutInsertionDef = System.currentTimeMillis();
            for (int i = 0; i < taille; i++) {
                arnOrdonnee.add(i);
            }
            long finInsertionDef = System.currentTimeMillis();
            System.out.println("Durée de construction (insertion ordonnée) : " + (finInsertionDef - debutInsertionDef) + " ms");

            long debutRechercheDef = System.currentTimeMillis();
            for (int cle : clesRecherche) {
                arnOrdonnee.contains(cle);
            }
            long finRechercheDef = System.currentTimeMillis();
            System.out.println("Durée totale de recherche : " + (finRechercheDef - debutRechercheDef) + " ms");
            System.out.println("Durée moyenne par clé : " + (double)(finRechercheDef - debutRechercheDef) / clesRecherche.length + " ms");

            System.out.println("=====================================================================");
        }
    }
}
