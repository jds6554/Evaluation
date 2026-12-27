package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HommeService extends AbstractService<Homme> {
    public HommeService() {
        super(Homme.class);
    }

    public List<Femme> findEpousesEntreDeuxDates(int hommeId, Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT DISTINCT m.femme FROM Mariage m " +
                            "WHERE m.homme.id = :hommeId AND m.dateDebut BETWEEN :d1 AND :d2", Femme.class)
                    .setParameter("hommeId", hommeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }

    public void afficherMariagesHomme(int hommeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Homme homme = session.get(Homme.class, hommeId);
            if (homme == null) {
                System.out.println("Homme introuvable : " + hommeId);
                return;
            }
            List<Mariage> mariages = session.createQuery(
                            "FROM Mariage m WHERE m.homme.id = :hommeId", Mariage.class)
                    .setParameter("hommeId", hommeId)
                    .list();

            List<Mariage> enCours = new ArrayList<>();
            List<Mariage> echoues = new ArrayList<>();
            for (Mariage m : mariages) {
                if (m.getDateFin() == null) {
                    enCours.add(m);
                } else {
                    echoues.add(m);
                }
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("Nom : " + homme.getNom().toUpperCase() + " " + homme.getPrenom().toUpperCase());

            System.out.println("Mariages En Cours :");
            int i = 1;
            for (Mariage m : enCours) {
                System.out.printf("%d. Femme : %-15s Date Début : %-12s Nbr Enfants : %d%n",
                        i++,
                        m.getFemme().getPrenom().toUpperCase() + " " + m.getFemme().getNom().toUpperCase(),
                        sdf.format(m.getDateDebut()),
                        m.getNbrEnfant());
            }

            System.out.println("\nMariages échoués :");
            i = 1;
            for (Mariage m : echoues) {
                System.out.printf("%d. Femme : %-15s Date Début : %s%nDate Fin : %-14s Nbr Enfants : %d%n",
                        i++,
                        m.getFemme().getPrenom().toUpperCase() + " " + m.getFemme().getNom().toUpperCase(),
                        sdf.format(m.getDateDebut()),
                        sdf.format(m.getDateFin()),
                        m.getNbrEnfant());
            }
        }
    }
}
