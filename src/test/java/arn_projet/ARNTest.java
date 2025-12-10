package arn_projet;
/*
 * @author ck222951 - khalil chafik.
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

class ARNTest {

    // Test de la taille de l'arbre
    @Test
    void testSize() {
        ARN<Integer> arbre = new ARN<>();
        assertEquals(0, arbre.size());  // L'arbre est vide initialement

        arbre.add(10);
        arbre.add(20);
        arbre.add(5);
        assertEquals(3, arbre.size());  // Trois éléments ajoutés
    }

    // Test du constructeur par défaut
    @Test
    void testARN() {
        ARN<Integer> arbre = new ARN<>();
        assertNotNull(arbre);  // Vérifier que l'arbre est bien initialisé
        assertEquals(0, arbre.size());  // Un arbre nouvellement créé doit avoir une taille de 0
    }

    // Test du constructeur avec un comparateur
    @Test
    void testARNComparator() {
        ARN<Integer> arbre = new ARN<>(Comparator.reverseOrder());
        arbre.add(10);
        arbre.add(20);
        arbre.add(5);
        
        // Vérifier que les éléments sont dans l'ordre décroissant
        Iterator<Integer> iterator = arbre.iterator();
        assertEquals(Integer.valueOf(20), iterator.next());
        assertEquals(Integer.valueOf(10), iterator.next());
        assertEquals(Integer.valueOf(5), iterator.next());
    }

    // Test du constructeur avec une collection
    @Test
    void testARNCollection() {
        Collection<Integer> collection = Arrays.asList(10, 20, 5);
        ARN<Integer> arbre = new ARN<>(collection);
        assertEquals(3, arbre.size());  // L'arbre doit contenir 3 éléments
    }

    // Test de l'itérateur
    @Test
    void testIterator() {
        ARN<Integer> arbre = new ARN<>();
        arbre.add(10);
        arbre.add(20);
        arbre.add(5);

        Iterator<Integer> iterator = arbre.iterator();
        assertTrue(iterator.hasNext());
        assertEquals(Integer.valueOf(5), iterator.next());  // Le plus petit élément
        assertTrue(iterator.hasNext());
        assertEquals(Integer.valueOf(10), iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(Integer.valueOf(20), iterator.next());
    }

    // Test de la hauteur de l'arbre
    @Test
    void testHauteur() {
        ARN<Integer> arbre = new ARN<>();
        assertEquals(0, arbre.hauteur());  // L'arbre est vide

        arbre.add(10);
        arbre.add(20);
        arbre.add(5);
        assertEquals(2, arbre.hauteur());  // Hauteur après l'ajout de 3 éléments
    }

    // Test de la méthode contains
    @Test
    void testContains() {
        ARN<Integer> arbre = new ARN<>();
        arbre.add(10);
        arbre.add(20);
        arbre.add(5);

        assertTrue(arbre.contains(10));  // L'arbre doit contenir 10
        assertFalse(arbre.contains(30));  // L'arbre ne doit pas contenir 30
    }

    // Test de la méthode remove
    @Test
    void testRemove() {
        ARN<Integer> arbre = new ARN<>();
        arbre.add(10);  
        arbre.add(20);  
        arbre.add(5);   
     // Avant suppression
        assertTrue(arbre.contains(10));  
        assertTrue(arbre.contains(20));  
        assertTrue(arbre.contains(5));  

        // Suppression de 10
        assertTrue(arbre.remove(10));  

        // Après suppression
        assertFalse(arbre.contains(10));  
        assertTrue(arbre.contains(20));   
        assertTrue(arbre.contains(5));   

        // Vérification de la taille après suppression
        assertEquals(2, arbre.size()); 
        }

    // Test de l'ajout d'un élément
    @Test
    void testAddE() {
        ARN<Integer> arbre = new ARN<>();
        arbre.add(10);
        assertTrue(arbre.contains(10));  // Vérifier que 10 est ajouté à l'arbre
    }

    // Test de l'ajout de plusieurs éléments
    @Test
    void testAddAllCollection() {
        Collection<Integer> collection = Arrays.asList(10, 20, 5);
        ARN<Integer> arbre = new ARN<>();
        arbre.addAll(collection);

        assertTrue(arbre.contains(10));
        assertTrue(arbre.contains(20));
        assertTrue(arbre.contains(5));
        assertEquals(3, arbre.size());  // La taille doit être 3 après ajout de tous les éléments
    }

   
}
