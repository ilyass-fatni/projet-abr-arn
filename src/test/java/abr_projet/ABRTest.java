package abr_projet;
/*
 * @author ck222951 - khalil chafik.
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

class ABRTest {

    @Test
    void testSize() {
        ABR<Integer> arbre = new ABR<>();
        assertEquals(0, arbre.size());  // Le taille initiale de l'arbre doit être 0
        
        arbre.ajouter(10);
        assertEquals(1, arbre.size());  // Après avoir ajouté un élément, la taille doit être 1
        
        arbre.ajouter(20);
        arbre.ajouter(5);
        assertEquals(3, arbre.size());  // Après avoir ajouté trois éléments, la taille doit être 3
    }

    @Test
    void testABRComparator() {
        Comparator<Integer> comparateur = (x, y) -> Integer.compare(x, y);
        ABR<Integer> arbre = new ABR<>(comparateur);
        
        arbre.ajouter(15);
        arbre.ajouter(25);
        arbre.ajouter(5);

        // Vérifier si les éléments ont été ajoutés dans l'ordre correct 
        assertTrue(arbre.rechercher(15) != null);
        assertTrue(arbre.rechercher(25) != null);
        assertTrue(arbre.rechercher(5) != null);
    }

    @Test
    void testABRCollection() {
        List<Integer> liste = Arrays.asList(10, 20, 5, 15);
        ABR<Integer> arbre = new ABR<>(liste);
        
        // Vérifier si tous les éléments de la collection ont été ajoutés à l'arbre
        assertTrue(arbre.rechercher(10) != null);
        assertTrue(arbre.rechercher(20) != null);
        assertTrue(arbre.rechercher(5) != null);
        assertTrue(arbre.rechercher(15) != null);
    }

    @Test
    void testIterator() {
        ABR<Integer> arbre = new ABR<>();
        arbre.ajouter(10);
        arbre.ajouter(5);
        arbre.ajouter(15);
        
        // Vérifier que l'itérateur renvoie les éléments dans l'ordre croissant
        Iterator<Integer> it = arbre.iterator();
        assertTrue(it.hasNext());
        assertEquals(5, it.next());
        assertEquals(10, it.next());
        assertEquals(15, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void testAjouterTous() {
        ABR<Integer> arbre = new ABR<>();
        List<Integer> liste = Arrays.asList(10, 20, 5);
        
        arbre.ajouterTous(liste);
        
        // Vérifier si tous les éléments ont été ajoutés correctement
        assertTrue(arbre.rechercher(10) != null);
        assertTrue(arbre.rechercher(20) != null);
        assertTrue(arbre.rechercher(5) != null);
    }

    @Test
    void testRechercher() {
        ABR<Integer> arbre = new ABR<>();
        arbre.ajouter(10);
        arbre.ajouter(5);
        arbre.ajouter(20);
        
        assertNotNull(arbre.rechercher(10));  // L'élément 10 doit être trouvé
        assertNull(arbre.rechercher(15));  // L'élément 15 n'existe pas
    }

    @Test
    void testSupprimer() {
        ABR<Integer> arbre = new ABR<>();
        arbre.ajouter(10);
        arbre.ajouter(5);
        arbre.ajouter(20);
        
        assertTrue(arbre.supprimer(10));  // Suppression de l'élément 10
        assertNull(arbre.rechercher(10));  // Vérifier si 10 a bien été supprimé
        
        assertFalse(arbre.supprimer(15));  // 15 n'existe pas donc la suppression échoue
    }


    @Test
    void testAjouter() {
        ABR<Integer> arbre = new ABR<>();
        arbre.ajouter(10);
        arbre.ajouter(20);
        arbre.ajouter(5);
        
        // Vérifier si les éléments sont correctement ajoutés
        assertTrue(arbre.rechercher(10) != null);
        assertTrue(arbre.rechercher(20) != null);
        assertTrue(arbre.rechercher(5) != null);
    }
    void testToString() {
        // Crée un arbre vide
        ABR<Integer> arbreVide = new ABR<>();
        String representationVide = arbreVide.toString();
        assertEquals("", representationVide, "L'arbre vide doit être représenté par une chaîne vide.");

        // Crée un arbre avec trois éléments
        ABR<Integer> arbre = new ABR<>();
        arbre.ajouter(10);
        arbre.ajouter(5);
        arbre.ajouter(20);

        // Représentation attendue de l'arbre avec trois éléments
        String representationAttendue = 
                "        +-- 20\n" +
                "    |-- 10 --|\n" +
                "        +-- 5\n";

        // on vérifie si la méthode toString() produit une représentation correcte de l'arbre
        String representationArbre = arbre.toString();
        assertTrue(representationArbre.contains("10"), "L'arbre doit contenir l'élément 10");
        assertTrue(representationArbre.contains("5"), "L'arbre doit contenir l'élément 5");
        assertTrue(representationArbre.contains("20"), "L'arbre doit contenir l'élément 20");

        // Vérifie si la représentation de l'arbre est correcte
        assertEquals(representationAttendue, representationArbre);
    }

}
