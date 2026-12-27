package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestEtatCivil {
    public static void main(String[] args) throws Exception {
        HommeService hs = new HommeService();
        FemmeService fs = new FemmeService();
        MariageService ms = new MariageService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Créer 10 femmes
        Femme f1 = new Femme("Rami", "Salima", "0600000001", "Casablanca", sdf.parse("01/01/1970"));
        Femme f2 = new Femme("Ali", "Amal", "0600000002", "Rabat", sdf.parse("05/05/1975"));
        Femme f3 = new Femme("Alaoui", "Wafa", "0600000003", "Fès", sdf.parse("12/08/1980"));
        Femme f4 = new Femme("Alami", "Karima", "0600000004", "Marrakech", sdf.parse("20/03/1968"));
        Femme f5 = new Femme("Bennani", "Nadia", "0600000005", "Tanger", sdf.parse("14/02/1982"));
        Femme f6 = new Femme("Chraibi", "Sanaa", "0600000006", "Agadir", sdf.parse("30/11/1985"));
        Femme f7 = new Femme("Idrissi", "Khadija", "0600000007", "Oujda", sdf.parse("19/07/1978"));
        Femme f8 = new Femme("Tazi", "Zineb", "0600000008", "Meknès", sdf.parse("22/09/1990"));
        Femme f9 = new Femme("Fassi", "Houda", "0600000009", "Kénitra", sdf.parse("10/10/1988"));
        Femme f10 = new Femme("Berrada", "Imane", "0600000010", "Tétouan", sdf.parse("03/04/1992"));

        Femme[] femmes = {f1, f2, f3, f4, f5, f6, f7, f8, f9, f10};
        for (Femme f : femmes) fs.create(f);

        // Créer 5 hommes
        Homme h1 = new Homme("Safi", "Said", "0611111111", "Casablanca", sdf.parse("10/06/1965"));
        Homme h2 = new Homme("Mansouri", "Omar", "0611111112", "Rabat", sdf.parse("15/09/1972"));
        Homme h3 = new Homme("Amrani", "Youssef", "0611111113", "Fès", sdf.parse("20/01/1976"));
        Homme h4 = new Homme("Kabbaj", "Hassan", "0611111114", "Marrakech", sdf.parse("05/12/1980"));
        Homme h5 = new Homme("Ziani", "Rachid", "0611111115", "Tanger", sdf.parse("25/07/1983"));

        Homme[] hommes = {h1, h2, h3, h4, h5};
        for (Homme h : hommes) hs.create(h);

        // Mariages de SAFI SAID (4 femmes au total : 3 en cours + 1 échoué)
        ms.create(new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1));
        ms.create(new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2));
        ms.create(new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3));
        ms.create(new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4));

        // Autres mariages pour tester "femmes mariées 2 fois ou plus"
        ms.create(new Mariage(sdf.parse("01/06/1992"), sdf.parse("01/06/1994"), 1, h2, f4));
        ms.create(new Mariage(sdf.parse("10/05/2002"), null, 2, h3, f5));
        ms.create(new Mariage(sdf.parse("15/08/2005"), sdf.parse("15/08/2007"), 0, h4, f5));

        System.out.println("=== 1. Liste des femmes ===");
        for (Femme f : fs.findAll()) {
            System.out.println(f);
        }

        System.out.println("\n=== 2. Femme la plus âgée ===");
        System.out.println(fs.findFemmeLaPlusAgee());

        System.out.println("\n=== 3. Épouses de " + h1.getNom() + " " + h1.getPrenom() + " entre 1990 et 2005 ===");
        List<Femme> epouses = hs.findEpousesEntreDeuxDates(h1.getId(), sdf.parse("01/01/1990"), sdf.parse("31/12/2005"));
        for (Femme f : epouses) {
            System.out.println(f);
        }

        System.out.println("\n=== 4. Nombre d'enfants de " + f1.getPrenom() + " " + f1.getNom() + " entre 1989 et 2005 ===");
        System.out.println("Nombre d'enfants : " + fs.nombreEnfantsEntreDates(f1.getId(), sdf.parse("01/01/1989"), sdf.parse("31/12/2005")));

        System.out.println("\n=== 5. Femmes mariées deux fois ou plus ===");
        for (Femme f : fs.findFemmesMarieesAuMoinsDeuxFois()) {
            System.out.println(f);
        }

        System.out.println("\n=== 6. Nombre d'hommes mariés à 4 femmes entre 1988 et 2005 ===");
        long nbHommes4 = fs.countHommesMariesAQuatreFemmesEntreDates(sdf.parse("01/01/1988"), sdf.parse("31/12/2005"));
        System.out.println("Nombre d'hommes : " + nbHommes4);

        System.out.println("\n=== 7. Détails des mariages de SAFI SAID ===");
        hs.afficherMariagesHomme(h1.getId());
    }
}
