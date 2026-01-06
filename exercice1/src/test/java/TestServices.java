
import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.ProduitService;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

public class TestServices {

    private CategorieService categorieService;
    private ProduitService produitService;
    private Categorie testCategorie;

    @Before
    public void setUp() {
        categorieService = new CategorieService();
        produitService = new ProduitService();
        testCategorie = new Categorie();
        testCategorie.setCode("TEST");
        testCategorie.setLibelle("Catégorie Test");
        categorieService.create(testCategorie);
    }

    @Test
    public void testCreateProduit() {
        Produit produit = new Produit();
        produit.setReference("TEST01");
        produit.setPrix(99.99f);
        produit.setCategorie(testCategorie);
        boolean result = produitService.create(produit);
        assertTrue("Le produit devrait être créé", result);
        assertNotNull("L'ID du produit devrait être généré", produit.getId());
    }

    @Test
    public void testFindProductsByCategory() {
        Produit p1 = new Produit();
        p1.setReference("TEST01");
        p1.setPrix(100f);
        p1.setCategorie(testCategorie);
        produitService.create(p1);

        Produit p2 = new Produit();
        p2.setReference("TEST02");
        p2.setPrix(200f);
        p2.setCategorie(testCategorie);
        produitService.create(p2);

        List<Produit> produits = produitService.findProductsByCategory(testCategorie);
        assertNotNull("La liste ne devrait pas être null", produits);
        assertEquals("Devrait trouver 2 produits", 2, produits.size());
    }

    @Test
    public void testFindProductsAbovePrice() {
        Produit p1 = new Produit();
        p1.setReference("CHEAP");
        p1.setPrix(50f);
        p1.setCategorie(testCategorie);
        produitService.create(p1);

        Produit p2 = new Produit();
        p2.setReference("EXPENSIVE");
        p2.setPrix(150f);
        p2.setCategorie(testCategorie);
        produitService.create(p2);

        List<Produit> produits = produitService.findProductsAbovePrice(100f);
        assertTrue("Devrait trouver au moins 1 produit > 100 DH", produits.size() >= 1);
    }
}