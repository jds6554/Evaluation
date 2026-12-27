package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class ProjetService extends AbstractService<Projet> {
    public ProjetService() {
        super(Projet.class);
    }

    public List<Tache> findTachesPlanifiees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Tache t WHERE t.projet.id = :projId", Tache.class)
                    .setParameter("projId", projetId)
                    .list();
        }
    }

    public void afficherTachesRealisees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet == null) {
                System.out.println("Projet introuvable : " + projetId);
                return;
            }
            SimpleDateFormat headerFmt = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            SimpleDateFormat rowFmt = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("Projet : " + projet.getId()
                    + "      Nom : " + projet.getNom()
                    + "     Date début : " + headerFmt.format(projet.getDateDebut()));
            System.out.println("Liste des tâches:");
            System.out.printf("%-4s%-15s%-20s%s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");

            List<EmployeTache> realisees = session.createQuery(
                            "FROM EmployeTache et WHERE et.tache.projet.id = :projId", EmployeTache.class)
                    .setParameter("projId", projetId)
                    .list();
            for (EmployeTache et : realisees) {
                System.out.printf("%-4d%-15s%-20s%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        rowFmt.format(et.getDateDebutReelle()),
                        rowFmt.format(et.getDateFinReelle()));
            }
        }
    }
}
