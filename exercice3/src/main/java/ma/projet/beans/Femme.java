package ma.projet.beans;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "femmes")
@NamedNativeQuery(
    name = "Femme.nombreEnfantsEntreDates",
    query = "SELECT COALESCE(SUM(m.nbr_enfant), 0) FROM mariages m " +
            "WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :d1 AND :d2"
)
@NamedQuery(
    name = "Femme.marieesAuMoinsDeuxFois",
    query = "SELECT f FROM Femme f WHERE SIZE(f.mariages) >= 2"
)
public class Femme extends Personne {
    @OneToMany(mappedBy = "femme", fetch = FetchType.LAZY)
    private List<Mariage> mariages;

    public Femme() {
    }

    public Femme(String nom, String prenom, String telephone, String adresse, Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    @Override
    public String toString() {
        return "Femme{id=" + getId() + ", nom='" + getNom() + "', prenom='" + getPrenom() + "', dateNaissance=" + getDateNaissance() + "}";
    }
}
