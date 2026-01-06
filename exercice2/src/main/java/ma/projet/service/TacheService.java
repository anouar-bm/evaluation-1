package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class TacheService implements IDao<Tache> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Tache create(Tache o) {
        sessionFactory.getCurrentSession().save(o);
        return o;
    }

    @Override
    public Tache update(Tache o) {
        sessionFactory.getCurrentSession().update(o);
        return o;
    }

    @Override
    public void delete(Tache o) {
        sessionFactory.getCurrentSession().delete(o);
    }

    @Override
    public Tache findById(int id) {
        return sessionFactory.getCurrentSession().get(Tache.class, id);
    }

    @Override
    public List<Tache> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Tache", Tache.class).list();
    }

    public List<Tache> getTachesPrixSuperieur1000() {
        return sessionFactory.getCurrentSession()
                .createNamedQuery("Tache.findByPrixSuperieur", Tache.class)
                .setParameter("prix", 1000.0)
                .list();
    }

    public List<Tache> getTachesEntreDates(Date debut, Date fin) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Tache t where t.dateDebut >= :debut and t.dateFin <= :fin", Tache.class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .list();
    }
}