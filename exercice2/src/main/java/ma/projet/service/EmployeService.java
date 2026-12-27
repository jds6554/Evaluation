package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployeService extends AbstractService<Employe> {
    public EmployeService() {
        super(Employe.class);
    }

    public List<Tache> findTachesRealiseesParEmploye(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT DISTINCT et.tache FROM EmployeTache et WHERE et.employe.id = :empId",
                            Tache.class)
                    .setParameter("empId", employeId)
                    .list();
        }
    }

    public List<Projet> findProjetsGeresParEmploye(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Projet p WHERE p.chefProjet.id = :empId",
                            Projet.class)
                    .setParameter("empId", employeId)
                    .list();
        }
    }
}
