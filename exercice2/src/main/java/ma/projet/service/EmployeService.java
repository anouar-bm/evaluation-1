package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.Hibernate;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class EmployeService implements IDao<Employe> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Employe create(Employe o) {
        sessionFactory.getCurrentSession().save(o);
        return o;
    }

    @Override
    public Employe update(Employe o) {
        sessionFactory.getCurrentSession().update(o);
        return o;
    }

    @Override
    public void delete(Employe o) {
        sessionFactory.getCurrentSession().delete(o);
    }

    @Override
    public Employe findById(int id) {
        return sessionFactory.getCurrentSession().get(Employe.class, id);
    }

    @Override
    public List<Employe> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Employe", Employe.class).list();
    }

    public List<Tache> getTachesRealisees(int employeId) {
        Employe employe = findById(employeId);
        List<Tache> taches = new ArrayList<>();
        if (employe != null) {
            Hibernate.initialize(employe.getEmployeTaches());
            for (EmployeTache et : employe.getEmployeTaches()) {
                Hibernate.initialize(et.getTache());
                taches.add(et.getTache());
            }
        }
        return taches;
    }

    public List<Projet> getProjetsGeres(int employeId) {
        Employe employe = findById(employeId);
        if (employe != null) {
            Hibernate.initialize(employe.getProjets());
            return employe.getProjets();
        }
        return new ArrayList<>();
    }
}