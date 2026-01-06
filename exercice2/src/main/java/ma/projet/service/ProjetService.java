package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.Hibernate;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.text.SimpleDateFormat;
import java.util.List;

@Service
@Transactional
public class ProjetService implements IDao<Projet> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Projet create(Projet o) {
        sessionFactory.getCurrentSession().save(o);
        return o;
    }

    @Override
    public Projet update(Projet o) {
        sessionFactory.getCurrentSession().update(o);
        return o;
    }

    @Override
    public void delete(Projet o) {
        sessionFactory.getCurrentSession().delete(o);
    }

    @Override
    public Projet findById(int id) {
        return sessionFactory.getCurrentSession().get(Projet.class, id);
    }

    @Override
    public List<Projet> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Projet", Projet.class).list();
    }

    public List<Tache> getTachesPlanifiees(int projetId) {
        Projet projet = findById(projetId);
        if (projet != null) {
            Hibernate.initialize(projet.getTaches());
            return projet.getTaches();
        }
        return null;
    }

    public void afficherTachesRealisees(int projetId) {
        Projet projet = findById(projetId);
        if (projet != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat sdfMonth = new SimpleDateFormat("dd MMMM yyyy");

            System.out.println("Projet : " + projet.getId() + "      Nom : " + projet.getNom() +
                    "     Date début : " + sdfMonth.format(projet.getDateDebut()));
            System.out.println("Liste des tâches:");
            System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

            Hibernate.initialize(projet.getTaches());
            for (Tache tache : projet.getTaches()) {
                Hibernate.initialize(tache.getEmployeTaches());
                if (!tache.getEmployeTaches().isEmpty()) {
                    EmployeTache et = tache.getEmployeTaches().get(0);
                    System.out.printf("%-4d%-15s%-20s%-20s%n",
                            tache.getId(),
                            tache.getNom(),
                            sdf.format(et.getDateDebutReelle()),
                            sdf.format(et.getDateFinReelle()));
                }
            }
        }
    }
}