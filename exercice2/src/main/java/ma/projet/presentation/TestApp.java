package ma.projet.presentation;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.util.HibernateConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.text.SimpleDateFormat;
import java.util.List;

public class TestApp {

    public static void main(String[] args) {
        try {
            ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

            EmployeService employeService = context.getBean(EmployeService.class);
            ProjetService projetService = context.getBean(ProjetService.class);
            TacheService tacheService = context.getBean(TacheService.class);
            EmployeTacheService employeTacheService = context.getBean(EmployeTacheService.class);

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            Employe emp1 = new Employe("Alami", "Ahmed", "0612345678");
            Employe emp2 = new Employe("Benjelloun", "Sara", "0623456789");
            employeService.create(emp1);
            employeService.create(emp2);

            Projet projet1 = new Projet("Gestion de stock", sdf.parse("14/01/2025"),
                    sdf.parse("30/06/2025"), emp1);
            projetService.create(projet1);

            Tache tache1 = new Tache("Analyse", sdf.parse("15/01/2025"),
                    sdf.parse("28/02/2025"), 1200, projet1);
            Tache tache2 = new Tache("Conception", sdf.parse("01/03/2025"),
                    sdf.parse("31/03/2025"), 1500, projet1);
            Tache tache3 = new Tache("Développement", sdf.parse("01/04/2025"),
                    sdf.parse("30/04/2025"), 800, projet1);
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);

            EmployeTache et1 = new EmployeTache(emp2, tache1,
                    sdf.parse("10/02/2025"),
                    sdf.parse("20/02/2025"));
            EmployeTache et2 = new EmployeTache(emp2, tache2,
                    sdf.parse("10/03/2025"),
                    sdf.parse("15/03/2025"));
            EmployeTache et3 = new EmployeTache(emp2, tache3,
                    sdf.parse("10/04/2025"),
                    sdf.parse("25/04/2025"));
            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);

            System.out.println("\nTâches réalisées par l'employé ");
            List<Tache> tachesEmp = employeService.getTachesRealisees(emp2.getId());
            for (Tache t : tachesEmp) {
                System.out.println("Tâche: " + t.getNom());
            }

            System.out.println("\n Projets gérés par l'employé ");
            List<Projet> projetsEmp = employeService.getProjetsGeres(emp1.getId());
            for (Projet p : projetsEmp) {
                System.out.println("Projet: " + p.getNom());
            }

            System.out.println("\n Tâches planifiées du projet ");
            List<Tache> tachesPlan = projetService.getTachesPlanifiees(projet1.getId());
            for (Tache t : tachesPlan) {
                System.out.println("Tâche: " + t.getNom() + " - Prix: " + t.getPrix());
            }

            System.out.println("\n Tâches réalisées avec dates réelles");
            projetService.afficherTachesRealisees(projet1.getId());

            System.out.println("\nTâches avec prix > 1000 DH");
            List<Tache> tachesPrix = tacheService.getTachesPrixSuperieur1000();
            for (Tache t : tachesPrix) {
                System.out.println("Tâche: " + t.getNom() + " - Prix: " + t.getPrix());
            }

            System.out.println("\nTâches entre deux dates");
            List<Tache> tachesDates = tacheService.getTachesEntreDates(
                    sdf.parse("01/03/2025"), sdf.parse("31/03/2025"));
            for (Tache t : tachesDates) {
                System.out.println("Tâche: " + t.getNom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}