
import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Tache;
import ma.projet.classes.Projet;
import ma.projet.service.EmployeService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceTest {

    @InjectMocks
    private EmployeService service;

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @BeforeEach
    void setUp() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    void create_calls_save_and_returns_entity() {
        Employe e = new Employe("Nom", "Prenom", "0600000000");
        Employe result = service.create(e);
        verify(session).save(e);
        assertSame(e, result);
    }

    @Test
    void findById_returns_entity() {
        Employe e = new Employe("N", "P", "06");
        when(session.get(Employe.class, 1)).thenReturn(e);
        Employe res = service.findById(1);
        assertSame(e, res);
    }

    @Test
    void findAll_returns_list() {
        Query<Employe> query = mock(Query.class);
        List<Employe> list = Arrays.asList(new Employe("A", "B", "06"));
        when(session.createQuery("from Employe", Employe.class)).thenReturn(query);
        when(query.list()).thenReturn(list);

        List<Employe> res = service.findAll();
        assertSame(list, res);
    }

    @Test
    void getTachesRealisees_returns_taches_list() {
        int id = 1;
        Employe mockEmploye = mock(Employe.class);
        EmployeTache et = mock(EmployeTache.class);
        Tache tache = mock(Tache.class);

        when(et.getTache()).thenReturn(tache);
        List<EmployeTache> ets = new ArrayList<>();
        ets.add(et);
        when(mockEmploye.getEmployeTaches()).thenReturn(ets);
        when(session.get(Employe.class, id)).thenReturn(mockEmploye);

        List<Tache> res = service.getTachesRealisees(id);
        assertEquals(1, res.size());
        assertSame(tache, res.get(0));
    }

    @Test
    void getProjetsGeres_returns_projets_list() {
        int id = 2;
        Employe mockEmploye = mock(Employe.class);
        Projet p = mock(Projet.class);
        List<Projet> ps = new ArrayList<>();
        ps.add(p);
        when(mockEmploye.getProjets()).thenReturn(ps);
        when(session.get(Employe.class, id)).thenReturn(mockEmploye);

        List<Projet> res = service.getProjetsGeres(id);
        assertEquals(1, res.size());
        assertSame(p, res.get(0));
    }
}