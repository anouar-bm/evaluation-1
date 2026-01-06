package ma.projet.presentation;

import java.text.SimpleDateFormat;
import java.util.Date;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

public class Test {

    public static void main(String[] args) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        HommeService hs = new HommeService();
        FemmeService fs = new FemmeService();
        MariageService ms = new MariageService();

        try {

            System.out.println("=== Creation de 10 femmes ===");
            Femme f1 = new Femme("Alami", "Fatima", "0601010101", "Casablanca", sdf.parse("1985-03-15"));
            Femme f2 = new Femme("Bennis", "Zineb", "0602020202", "Rabat", sdf.parse("1990-07-22"));
            Femme f3 = new Femme("Chakir", "Samira", "0603030303", "Fes", sdf.parse("1988-11-30"));
            Femme f4 = new Femme("Drissi", "Amina", "0604040404", "Marrakech", sdf.parse("1992-01-10"));
            Femme f5 = new Femme("El Amrani", "Laila", "0605050505", "Tanger", sdf.parse("1987-05-18"));
            Femme f6 = new Femme("Fassi", "Malika", "0606060606", "Meknes", sdf.parse("1991-09-25"));
            Femme f7 = new Femme("Ghazi", "Nadia", "0607070707", "Agadir", sdf.parse("1989-12-05"));
            Femme f8 = new Femme("Hassani", "Sanaa", "0608080808", "Oujda", sdf.parse("1993-04-14"));
            Femme f9 = new Femme("Idrissi", "Khadija", "0609090909", "Tetouan", sdf.parse("1986-08-20"));
            Femme f10 = new Femme("Jebli", "Houda", "0610101010", "Kenitra", sdf.parse("1994-02-28"));

            fs.create(f1);
            fs.create(f2);
            fs.create(f3);
            fs.create(f4);
            fs.create(f5);
            fs.create(f6);
            fs.create(f7);
            fs.create(f8);
            fs.create(f9);
            fs.create(f10);

            System.out.println("=== Creation de 5 hommes ===");
            Homme h1 = new Homme("Alaoui", "Mohammed", "0611111111", "Casablanca", sdf.parse("1980-01-15"));
            Homme h2 = new Homme("Benjelloun", "Ahmed", "0612121212", "Rabat", sdf.parse("1982-06-20"));
            Homme h3 = new Homme("Chraibi", "Youssef", "0613131313", "Fes", sdf.parse("1985-09-10"));
            Homme h4 = new Homme("Tazi", "Omar", "0614141414", "Marrakech", sdf.parse("1978-12-25"));
            Homme h5 = new Homme("Filali", "Karim", "0615151515", "Tanger", sdf.parse("1983-03-30"));

            hs.create(h1);
            hs.create(h2);
            hs.create(h3);
            hs.create(h4);
            hs.create(h5);

            System.out.println("=== Creation des mariages ===");
            ms.create(new Mariage(h1, f1, sdf.parse("2010-06-15"), sdf.parse("2015-03-20"), 2));
            ms.create(new Mariage(h1, f2, sdf.parse("2016-09-10"), null, 1));
            ms.create(new Mariage(h2, f3, sdf.parse("2008-04-22"), null, 3));
            ms.create(new Mariage(h2, f4, sdf.parse("2012-11-05"), sdf.parse("2014-07-18"), 0));
            ms.create(new Mariage(h3, f5, sdf.parse("2011-02-14"), null, 2));
            ms.create(new Mariage(h3, f1, sdf.parse("2017-08-30"), null, 1));
            ms.create(new Mariage(h4, f6, sdf.parse("2009-05-12"), null, 4));
            ms.create(new Mariage(h4, f7, sdf.parse("2013-10-20"), null, 2));
            ms.create(new Mariage(h4, f8, sdf.parse("2015-01-08"), null, 1));
            ms.create(new Mariage(h4, f9, sdf.parse("2017-06-25"), null, 0));
            ms.create(new Mariage(h5, f10, sdf.parse("2014-12-01"), null, 3));

            System.out.println("\nListe de toutes les femmes");
            for (Femme f : fs.findAll()) {
                System.out.println(f.getNom() + " " + f.getPrenom() + " - " + f.getDateNaissance());
            }

            System.out.println("\n Femme la plus agee ");
            Femme plusAgee = fs.getFemmePlusAgee();
            System.out.println(plusAgee.getNom() + " " + plusAgee.getPrenom() + " - " + plusAgee.getDateNaissance());

            System.out.println("\nEpouses de l'homme h1 entre 2010 et 2018 ");
            Homme homme1 = hs.findById(h1.getId());
            for (Femme f : hs.getEpousesEntreDeuxDates(homme1, sdf.parse("2010-01-01"), sdf.parse("2018-12-31"))) {
                System.out.println(f.getNom() + " " + f.getPrenom());
            }

            System.out.println("\nNombre d'enfants de f1 entre 2010 et 2018 ===");
            Femme femme1 = fs.findById(f1.getId());
            int nbEnfants = fs.getNombreEnfantsEntreDeuxDates(femme1, sdf.parse("2010-01-01"), sdf.parse("2018-12-31"));
            System.out.println("Nombre d'enfants: " + nbEnfants);

            System.out.println("\n Femmes mariees au moins deux fois ");
            for (Femme f : fs.getFemmesMarieesDeuxFois()) {
                System.out.println(f.getNom() + " " + f.getPrenom());
            }

            System.out.println("\n Nombre d'hommes maries a 4 femmes entre 2009 et 2018 ");
            int nbHommes = fs.getNombreHommesMariesPlusieurseFemmes(sdf.parse("2009-01-01"), sdf.parse("2018-12-31"));
            System.out.println("Nombre: " + nbHommes);

            System.out.println("\n Mariages de l'homme avec details ");
            Homme homme4 = hs.findById(h4.getId());
            hs.afficherMariagesHomme(homme4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}