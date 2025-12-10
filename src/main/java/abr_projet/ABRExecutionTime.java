package abr_projet;
/*
 * @author ck222951 - khalil chafik.
 */
import java.util.Random;

public class ABRExecutionTime {
	 public static void main(String[] args) {
	        int taille = 5000; // Nombre total de clés à insérer
	        int intervalle = 10000; // Intervalle des clés aléatoires
	        Random rd = new Random();

	        System.out.println("--------------------Insertion et Recherche dans ABR (Cas Aléatoire)--------------------");

	        ABR<Integer> abr = new ABR<>();
	        int[] tabCles = new int[taille];

	        // Génération de clés aléatoires
	        for (int i = 0; i < taille; i++) {
	            tabCles[i] = rd.nextInt(intervalle);
	        }

	        // Insertion aléatoire dans le ABR
	        long debutInsertion = System.currentTimeMillis();

	        for (int cle : tabCles) {
	            abr.ajouter(cle);
	        }

	        long finInsertion = System.currentTimeMillis();
	        long tempsInsertion = finInsertion - debutInsertion;

	        System.out.println("Durée de construction (insertion aléatoire): " + tempsInsertion + " ms");

	        // Préparation des clés pour la recherche
	        int n = taille / 2; // Nombre de recherches
	        int[] clesRecherche = new int[n * 2]; // Clés pour recherche (présentes et absentes)

	        // Génération de clés présentes et absentes
	        for (int i = 0; i < n; i++) {
	            clesRecherche[i] = tabCles[rd.nextInt(taille)]; // Clés aléatoires dans tabCles (présentes)
	            clesRecherche[n + i] = intervalle + rd.nextInt(intervalle); // Clés absentes
	        }

	        // Recherche des clés présentes et absentes
	        long debutRecherche = System.currentTimeMillis();
	
	        for (int cle : clesRecherche) {
	            abr.contains(cle);
	        }

	        long finRecherche = System.currentTimeMillis();
	        long tempsRecherche = finRecherche - debutRecherche;

	        System.out.println("Durée totale de recherche (clés présentes et absentes): " + tempsRecherche + " ms");
	        System.out.println("Durée moyenne de recherche par clé : " + (double) tempsRecherche / (n * 2) + " ms");

	        System.out.println("-----------------------------------------------------------------------");

	        // Cas défavorable : Insertion ordonnée (dans l'ordre croissant)
	        System.out.println("--------------------Insertion et Recherche dans ABR (Cas Défavorable - Ordre Croissant)--------------------");

	        ABR<Integer> abrDefavorable = new ABR<>();

	        // Insertion ordonnée dans le ABR (ordre croissant)
	        long debutInsertionDefavorable = System.currentTimeMillis();

	        for (int i = 0; i < taille; i++) {
	            abrDefavorable.ajouter(i); // Insertion dans l'ordre croissant
	        }

	        long finInsertionDefavorable = System.currentTimeMillis();
	        long tempsInsertionDefavorable = finInsertionDefavorable - debutInsertionDefavorable;

	        System.out.println("Durée de construction (insertion ordonnée): " + tempsInsertionDefavorable + " ms");

	        // Recherche des mêmes clés (présentes et absentes)
	        long debutRechercheDefavorable = System.currentTimeMillis();

	        for (int cle : clesRecherche) {
	            abrDefavorable.contains(cle);
	        }

	        long finRechercheDefavorable = System.currentTimeMillis();
	        long tempsRechercheDefavorable = finRechercheDefavorable - debutRechercheDefavorable;

	        System.out.println("Durée totale de recherche (clés présentes et absentes): " + tempsRechercheDefavorable + " ms");
	        System.out.println("Durée moyenne de recherche par clé : " + (double) tempsRechercheDefavorable / (n * 2) + " ms");

	    }
	}
