package ma.projet.beans;

import java.util.Date;
import javax.persistence.*;

@Entity
public class Mariage {

    @EmbeddedId
    private MariagePK pk;

    @ManyToOne
    @JoinColumn(name = "homme", insertable = false, updatable = false)
    private Homme homme;

    @ManyToOne
    @JoinColumn(name = "femme", insertable = false, updatable = false)
    private Femme femme;

    @Temporal(TemporalType.DATE)
    private Date dateFin;
    private int nbrEnfant;

    public Mariage() {
    }

    public Mariage(MariagePK pk, Date dateFin, int nbrEnfant) {
        this.pk = pk;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
    }

    public Mariage(Homme homme, Femme femme, Date dateDebut, Date dateFin, int nbrEnfant) {
        this.pk = new MariagePK(homme.getId(), femme.getId(), dateDebut);
        this.homme = homme;
        this.femme = femme;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
    }

    public MariagePK getPk() {
        return pk;
    }

    public void setPk(MariagePK pk) {
        this.pk = pk;
    }

    public Homme getHomme() {
        return homme;
    }

    public void setHomme(Homme homme) {
        this.homme = homme;
    }

    public Femme getFemme() {
        return femme;
    }

    public void setFemme(Femme femme) {
        this.femme = femme;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbrEnfant() {
        return nbrEnfant;
    }

    public void setNbrEnfant(int nbrEnfant) {
        this.nbrEnfant = nbrEnfant;
    }
}