package ma.projet.classes;

import javax.persistence.*;

@Entity
public class LigneCommandeProduit {

    @EmbeddedId
    private LigneCommandeProduitPK id;

    private int quantite;

    @ManyToOne
    @JoinColumn(name = "produitId", referencedColumnName = "id",
            insertable = false, updatable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "commandeId", referencedColumnName = "id",
            insertable = false, updatable = false)
    private Commande commande;

    public LigneCommandeProduit() {
    }

    public LigneCommandeProduit(Commande commande, Produit produit, int quantite) {
        this.commande = commande;
        this.produit = produit;
        this.quantite = quantite;
        this.id = new LigneCommandeProduitPK(commande.getId(), produit.getId());
    }

    // Getters et Setters
    public LigneCommandeProduitPK getId() {
        return id;
    }

    public void setId(LigneCommandeProduitPK id) {
        this.id = id;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
        if (this.id == null) {
            this.id = new LigneCommandeProduitPK();
        }
        this.id.setProduitId(produit.getId());
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
        if (this.id == null) {
            this.id = new LigneCommandeProduitPK();
        }
        this.id.setCommandeId(commande.getId());
    }
}