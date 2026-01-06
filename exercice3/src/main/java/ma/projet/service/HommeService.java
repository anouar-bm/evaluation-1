package ma.projet.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public boolean update(Homme o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public boolean delete(Homme o) {
        Session session = null;
        Transaction tx = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public Homme findById(int id) {
        Session session = null;
        Homme homme = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            homme = (Homme) session.get(Homme.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return homme;
    }

    @Override
    public List<Homme> findAll() {
        Session session = null;
        List<Homme> hommes = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            hommes = session.createQuery("from Homme").list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return hommes;
    }

    public List<Femme> getEpousesEntreDeuxDates(Homme homme, Date dateDebut, Date dateFin) {
        Session session = null;
        List<Femme> femmes = new ArrayList<>();
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            for (Mariage m : homme.getMariages()) {
                if (m.getPk().getDateDebut().after(dateDebut) && m.getPk().getDateDebut().before(dateFin)) {
                    femmes.add(m.getFemme());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return femmes;
    }

    public void afficherMariagesHomme(Homme homme) {
        System.out.println("Mariages de " + homme.getNom() + " " + homme.getPrenom() + ":");
        for (Mariage m : homme.getMariages()) {
            System.out.println("  Epouse: " + m.getFemme().getNom() + " " + m.getFemme().getPrenom());
            System.out.println("  Date debut: " + m.getPk().getDateDebut());
            System.out.println("  Date fin: " + m.getDateFin());
            System.out.println("  Nombre enfants: " + m.getNbrEnfant());
            System.out.println("  ---");
        }
    }
}