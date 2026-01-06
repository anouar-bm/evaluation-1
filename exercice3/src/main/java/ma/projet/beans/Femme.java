package ma.projet.beans;

import java.util.Date;
import java.util.List;
import javax.persistence.*;

@Entity
@NamedNativeQuery(
        name = "nbrEnfants",
        query = "SELECT SUM(m.nbrEnfant) FROM mariage m WHERE m.femme = :idFemme AND m.dateDebut BETWEEN :dateDebut AND :dateFin"
)
@NamedQuery(
        name = "femmesMarieesDeuxFois",
        query = "SELECT f FROM Femme f WHERE (SELECT COUNT(m) FROM Mariage m WHERE m.femme = f) >= 2"
)
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme", fetch = FetchType.EAGER)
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
}