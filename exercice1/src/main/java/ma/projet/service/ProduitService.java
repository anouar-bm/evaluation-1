package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit produit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(produit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Produit produit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(produit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Produit produit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(produit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Produit findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Produit.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Produit> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Produit", Produit.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Produit> findProductsByCategory(Categorie categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                    "FROM Produit p WHERE p.categorie = :categorie ORDER BY p.reference",
                    Produit.class);
            query.setParameter("categorie", categorie);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Produit> findProductsByCategory(int categorieId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                    "FROM Produit p WHERE p.categorie.id = :categorieId ORDER BY p.reference",
                    Produit.class);
            query.setParameter("categorieId", categorieId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Produit> findProductsBetweenDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT DISTINCT p FROM Produit p " +
                    "JOIN p.ligneCommandeProduits lcp " +
                    "JOIN lcp.commande c " +
                    "WHERE c.date BETWEEN :dateDebut AND :dateFin " +
                    "ORDER BY p.reference";

            Query<Produit> query = session.createQuery(hql, Produit.class);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

 public void displayProductsInOrder(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT lcp FROM LigneCommandeProduit lcp " +
                    "JOIN FETCH lcp.produit " +
                    "JOIN FETCH lcp.commande c " +
                    "WHERE c.id = :commandeId";

            Query query = session.createQuery(hql);
            query.setParameter("commandeId", commandeId);
            List<ma.projet.classes.LigneCommandeProduit> lignes = query.list();

            if (!lignes.isEmpty()) {
                ma.projet.classes.Commande commande = lignes.get(0).getCommande();
                SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy",
                        new Locale("fr", "FR"));

                System.out.println("\nCommande : " + commande.getId() +
                        "\tDate : " + sdf.format(commande.getDate()));
                System.out.println("Liste des produits :");
                System.out.println("Référence\tPrix\tQuantité");
                System.out.println("=========================================");

                for (ma.projet.classes.LigneCommandeProduit lcp : lignes) {
                    System.out.printf("%s\t\t%.0f DH\t%d%n",
                            lcp.getProduit().getReference(),
                            lcp.getProduit().getPrix(),
                            lcp.getQuantite());
                }
            } else {
                System.out.println("Aucune commande trouvée avec l'ID : " + commandeId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Produit> findProductsByCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT DISTINCT lcp.produit FROM LigneCommandeProduit lcp " +
                    "WHERE lcp.commande.id = :commandeId " +
                    "ORDER BY lcp.produit.reference";

            Query<Produit> query = session.createQuery(hql, Produit.class);
            query.setParameter("commandeId", commandeId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Produit> findProductsAbovePrice(float prix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createNamedQuery("findProductsByPrice", Produit.class);
            query.setParameter("prix", prix);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void displayExpensiveProducts() {
        List<Produit> produits = findProductsAbovePrice(100f);

        if (produits != null && !produits.isEmpty()) {
            System.out.println("Référence\tPrix\tCatégorie");
            for (Produit p : produits) {
                System.out.printf("%s\t\t%.2f DH\t%s%n",
                        p.getReference(),
                        p.getPrix(),
                        p.getCategorie().getLibelle());
            }
        } else {
            System.out.println("Aucun produit trouvé avec un prix supérieur à 100 DH");
        }
    }



}