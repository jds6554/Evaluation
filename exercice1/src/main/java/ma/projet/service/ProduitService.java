package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProduitService extends AbstractService<Produit> {
    public ProduitService() {
        super(Produit.class);
    }

    public List<Produit> findByCategorie(Categorie categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Produit p WHERE p.categorie.id = :catId", Produit.class)
                    .setParameter("catId", categorie.getId())
                    .list();
        }
    }

    public void afficherProduitsParCategorie(Categorie categorie) {
        List<Produit> produits = findByCategorie(categorie);
        System.out.println("Produits de la catégorie " + categorie.getLibelle() + " :");
        for (Produit p : produits) {
            System.out.println("  - " + p.getReference() + " | " + p.getPrix() + " DH");
        }
    }

    public List<Produit> findProduitsCommandesEntreDeuxDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT DISTINCT l.produit FROM LigneCommandeProduit l " +
                            "WHERE l.commande.date BETWEEN :d1 AND :d2", Produit.class)
                    .setParameter("d1", dateDebut)
                    .setParameter("d2", dateFin)
                    .list();
        }
    }

    public void afficherProduitsCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Commande commande = session.get(Commande.class, commandeId);
            if (commande == null) {
                System.out.println("Commande introuvable : " + commandeId);
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            System.out.println("Commande : " + commande.getId() + "     Date : " + sdf.format(commande.getDate()));
            System.out.println("Liste des produits :");
            System.out.printf("%-12s%-8s%s%n", "Référence", "Prix", "Quantité");

            List<LigneCommandeProduit> lignes = session.createQuery(
                            "FROM LigneCommandeProduit l WHERE l.commande.id = :cmdId", LigneCommandeProduit.class)
                    .setParameter("cmdId", commandeId)
                    .list();
            for (LigneCommandeProduit l : lignes) {
                Produit p = l.getProduit();
                System.out.printf("%-12s%-8s%d%n", p.getReference(), ((int) p.getPrix()) + " DH", l.getQuantite());
            }
        }
    }

    public List<Produit> findProduitsPrixSup100() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Produit.findByPrixSup", Produit.class)
                    .setParameter("prix", 100.0f)
                    .list();
        }
    }
}
