package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.LigneCommandeProduitPK;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class LigneCommandeProduitService implements IDao<LigneCommandeProduit> {

    @Override
    public boolean create(LigneCommandeProduit ligneCommandeProduit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Initialiser la clé composite si nécessaire
            if (ligneCommandeProduit.getId() == null) {
                LigneCommandeProduitPK pk = new LigneCommandeProduitPK(
                        ligneCommandeProduit.getCommande().getId(),
                        ligneCommandeProduit.getProduit().getId()
                );
                ligneCommandeProduit.setId(pk);
            }

            session.save(ligneCommandeProduit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(LigneCommandeProduit ligneCommandeProduit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(ligneCommandeProduit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(LigneCommandeProduit ligneCommandeProduit) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(ligneCommandeProduit);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public LigneCommandeProduit findById(int id) {
        // Cette méthode n'est pas applicable avec une clé composite
        throw new UnsupportedOperationException(
                "Utilisez findById(LigneCommandeProduitPK pk) ou findById(int commandeId, int produitId)");
    }


    public LigneCommandeProduit findById(LigneCommandeProduitPK pk) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(LigneCommandeProduit.class, pk);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public LigneCommandeProduit findById(int commandeId, int produitId) {
        LigneCommandeProduitPK pk = new LigneCommandeProduitPK(commandeId, produitId);
        return findById(pk);
    }

    @Override
    public List<LigneCommandeProduit> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM LigneCommandeProduit", LigneCommandeProduit.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public List<LigneCommandeProduit> findByCommandeId(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM LigneCommandeProduit lcp " +
                    "JOIN FETCH lcp.produit " +
                    "WHERE lcp.id.commandeId = :commandeId";
            Query<LigneCommandeProduit> query = session.createQuery(hql, LigneCommandeProduit.class);
            query.setParameter("commandeId", commandeId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<LigneCommandeProduit> findByProduitId(int produitId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM LigneCommandeProduit lcp " +
                    "JOIN FETCH lcp.commande " +
                    "WHERE lcp.id.produitId = :produitId";
            Query<LigneCommandeProduit> query = session.createQuery(hql, LigneCommandeProduit.class);
            query.setParameter("produitId", produitId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public double calculateTotalCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT SUM(lcp.quantite * p.prix) " +
                    "FROM LigneCommandeProduit lcp " +
                    "JOIN lcp.produit p " +
                    "WHERE lcp.id.commandeId = :commandeId";
            Query<Double> query = session.createQuery(hql, Double.class);
            query.setParameter("commandeId", commandeId);
            Double total = query.uniqueResult();
            return total != null ? total : 0.0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }


    public int getTotalQuantityForProduct(int produitId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT SUM(lcp.quantite) " +
                    "FROM LigneCommandeProduit lcp " +
                    "WHERE lcp.id.produitId = :produitId";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("produitId", produitId);
            Long total = query.uniqueResult();
            return total != null ? total.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void displayCommandeDetails(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<LigneCommandeProduit> lignes = findByCommandeId(commandeId);

            if (!lignes.isEmpty()) {
                System.out.println("\nDétail de la commande #" + commandeId + " ==========");
                System.out.println("Référence\tPrix Unit.\tQuantité\tTotal");

                double totalGeneral = 0;
                for (LigneCommandeProduit lcp : lignes) {
                    double sousTotal = lcp.getProduit().getPrix() * lcp.getQuantite();
                    totalGeneral += sousTotal;

                    System.out.printf("%s\t\t%.2f DH\t%d\t\t%.2f DH%n",
                            lcp.getProduit().getReference(),
                            lcp.getProduit().getPrix(),
                            lcp.getQuantite(),
                            sousTotal);
                }
                System.out.printf("TOTAL GÉNÉRAL: %.2f DH%n", totalGeneral);
            } else {
                System.out.println("Aucune ligne trouvée pour la commande #" + commandeId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}