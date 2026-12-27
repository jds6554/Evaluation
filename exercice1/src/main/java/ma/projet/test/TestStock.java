package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestStock {
    public static void main(String[] args) throws Exception {
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cmdService = new CommandeService();
        LigneCommandeService lcs = new LigneCommandeService();

        Categorie c1 = new Categorie("INF", "Informatique");
        Categorie c2 = new Categorie("PER", "Périphériques");
        cs.create(c1);
        cs.create(c2);

        Produit p1 = new Produit("ES12", 120, c1);
        Produit p2 = new Produit("ZR85", 100, c1);
        Produit p3 = new Produit("EE85", 200, c2);
        ps.create(p1);
        ps.create(p2);
        ps.create(p3);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date d1 = sdf.parse("14/03/2013");
        Commande cmd = new Commande(d1);
        cmdService.create(cmd);

        lcs.create(new LigneCommandeProduit(7, p1, cmd));
        lcs.create(new LigneCommandeProduit(14, p2, cmd));
        lcs.create(new LigneCommandeProduit(5, p3, cmd));

        System.out.println("=== 1. Produits par catégorie ===");
        ps.afficherProduitsParCategorie(c1);

        System.out.println("\n=== 2. Produits commandés entre deux dates ===");
        List<Produit> entreDates = ps.findProduitsCommandesEntreDeuxDates(
                sdf.parse("01/03/2013"), sdf.parse("31/03/2013"));
        for (Produit p : entreDates) {
            System.out.println(p);
        }

        System.out.println("\n=== 3. Produits d'une commande ===");
        ps.afficherProduitsCommande(cmd.getId());

        System.out.println("\n=== 4. Produits prix > 100 DH (requête nommée) ===");
        for (Produit p : ps.findProduitsPrixSup100()) {
            System.out.println(p);
        }
    }
}
