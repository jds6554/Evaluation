package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.Date;
import java.util.List;

public class FemmeService extends AbstractService<Femme> {
    public FemmeService() {
        super(Femme.class);
    }

    public int nombreEnfantsEntreDates(int femmeId, Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Object result = session.getNamedNativeQuery("Femme.nombreEnfantsEntreDates")
                    .setParameter("femmeId", femmeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getSingleResult();
            return result != null ? ((Number) result).intValue() : 0;
        }
    }

    public List<Femme> findFemmesMarieesAuMoinsDeuxFois() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Femme.marieesAuMoinsDeuxFois", Femme.class).list();
        }
    }

    public long countHommesMariesAQuatreFemmesEntreDates(Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Integer> cq = cb.createQuery(Integer.class);
            Root<Mariage> mariage = cq.from(Mariage.class);
            Join<Mariage, Homme> homme = mariage.join("homme");

            cq.select(homme.get("id"))
                    .where(cb.between(mariage.get("dateDebut"), d1, d2))
                    .groupBy(homme.get("id"))
                    .having(cb.equal(cb.countDistinct(mariage.get("femme")), 4L));

            return session.createQuery(cq).getResultList().size();
        }
    }

    public Femme findFemmeLaPlusAgee() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Femme f ORDER BY f.dateNaissance ASC", Femme.class)
                    .setMaxResults(1)
                    .uniqueResult();
        }
    }
}
