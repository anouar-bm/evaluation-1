package ma.projet.presentation;

import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.text.SimpleDateFormat;

public class TestApplication {

    public static void main(String[] args) {

        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cms = new CommandeService();
        LigneCommandeProduitService ls = new LigneCommandeProduitService();

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


            Categorie cat = new Categorie();
            cat.setCode("ELEC");
            cat.setLibelle("Électronique");
            cs.create(cat);

            Produit p1 = new Produit();
            p1.setReference("ES12");
            p1.setPrix(120f);
            p1.setCategorie(cat);
            ps.create(p1);

            Produit p2 = new Produit();
            p2.setReference("ZR85");
            p2.setPrix(100f);
            p2.setCategorie(cat);
            ps.create(p2);

            Produit p3 = new Produit();
            p3.setReference("EE85");
            p3.setPrix(200f);
            p3.setCategorie(cat);
            ps.create(p3);

            Commande cmd = new Commande();
            cmd.setDate(sdf.parse("14/03/2013"));
            cms.create(cmd);

            LigneCommandeProduit lcp1 = new LigneCommandeProduit();
            lcp1.setCommande(cmd);
            lcp1.setProduit(p1);
            lcp1.setQuantite(7);
            ls.create(lcp1);

            LigneCommandeProduit lcp2 = new LigneCommandeProduit();
            lcp2.setCommande(cmd);
            lcp2.setProduit(p2);
            lcp2.setQuantite(14);
            ls.create(lcp2);

            LigneCommandeProduit lcp3 = new LigneCommandeProduit();
            lcp3.setCommande(cmd);
            lcp3.setProduit(p3);
            lcp3.setQuantite(5);
            ls.create(lcp3);

            // Tests
            System.out.println("Produits par catégorie:");
            ps.findProductsByCategory(cat).forEach(p ->
                    System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));

            System.out.println("\n Produits entre dates:");
            ps.findProductsBetweenDates(sdf.parse("01/03/2013"), sdf.parse("31/03/2013"))
                    .forEach(p -> System.out.println(p.getReference()));

            System.out.println("\nProduits de la commande:");
            ps.displayProductsInOrder(cmd.getId());

            System.out.println("\n Produits > 100 DH:");
            ps.findProductsAbovePrice(100f).forEach(p ->
                    System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}