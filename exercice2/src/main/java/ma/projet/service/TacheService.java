package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class TacheService extends AbstractService<Tache> {
    public TacheService() {
        super(Tache.class);
    }

    public List<Tache> findTachesPrixSup1000() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Tache.findByPrixSup", Tache.class)
                    .setParameter("prix", 1000.0)
                    .list();
        }
    }

    public List<Tache> findTachesRealiseesEntreDeuxDates(Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT DISTINCT et.tache FROM EmployeTache et " +
                            "WHERE et.dateDebutReelle >= :d1 AND et.dateFinReelle <= :d2", Tache.class)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }
}
