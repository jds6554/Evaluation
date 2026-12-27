package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import java.text.SimpleDateFormat;

public class TestProjet {
    public static void main(String[] args) throws Exception {
        EmployeService es = new EmployeService();
        ProjetService ps = new ProjetService();
        TacheService ts = new TacheService();
        EmployeTacheService ets = new EmployeTacheService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Employe e1 = new Employe("Alami", "Karim", "0612345678");
        es.create(e1);

        Projet p1 = new Projet("Gestion de stock", sdf.parse("14/01/2013"), sdf.parse("30/06/2013"), e1);
        ps.create(p1);

        Tache t1 = new Tache("Analyse", sdf.parse("01/02/2013"), sdf.parse("20/02/2013"), 1500, p1);
        Tache t2 = new Tache("Conception", sdf.parse("01/03/2013"), sdf.parse("15/03/2013"), 900, p1);
        Tache t3 = new Tache("Développement", sdf.parse("01/04/2013"), sdf.parse("30/04/2013"), 3000, p1);
        ts.create(t1);
        ts.create(t2);
        ts.create(t3);

        ets.create(new EmployeTache(sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), e1, t1));
        ets.create(new EmployeTache(sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), e1, t2));
        ets.create(new EmployeTache(sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), e1, t3));

        System.out.println("=== 1. Tâches réalisées par l'employé ===");
        for (Tache t : es.findTachesRealiseesParEmploye(e1.getId())) {
            System.out.println(t);
        }

        System.out.println("\n=== 2. Projets gérés par l'employé ===");
        for (Projet p : es.findProjetsGeresParEmploye(e1.getId())) {
            System.out.println(p);
        }

        System.out.println("\n=== 3. Tâches planifiées pour le projet ===");
        for (Tache t : ps.findTachesPlanifiees(p1.getId())) {
            System.out.println(t);
        }

        System.out.println("\n=== 4. Tâches réalisées avec dates réelles ===");
        ps.afficherTachesRealisees(p1.getId());

        System.out.println("\n=== 5. Tâches prix > 1000 DH (requête nommée) ===");
        for (Tache t : ts.findTachesPrixSup1000()) {
            System.out.println(t);
        }

        System.out.println("\n=== 6. Tâches réalisées entre deux dates ===");
        for (Tache t : ts.findTachesRealiseesEntreDeuxDates(sdf.parse("01/02/2013"), sdf.parse("31/03/2013"))) {
            System.out.println(t);
        }
    }
}
