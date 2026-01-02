package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "lignes_commande")
public class LigneCommande implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numLC;
    private Integer qteCmd; // en Kg
    private Double prixLigne; // optionnel

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id")
    private Produit produit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id")
    private Commande commande;

    public LigneCommande() {}

    public LigneCommande(Long numLC, Integer qteCmd, Double prixLigne) {
        this.numLC = numLC;
        this.qteCmd = qteCmd;
        this.prixLigne = prixLigne;
    }

    public Long getNumLC() { return numLC; }
    public void setNumLC(Long numLC) { this.numLC = numLC; }
    public Integer getQteCmd() { return qteCmd; }
    public void setQteCmd(Integer qteCmd) { this.qteCmd = qteCmd; }
    public Double getPrixLigne() { return prixLigne; }
    public void setPrixLigne(Double prixLigne) { this.prixLigne = prixLigne; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }

    public Double getTotal() {
        if (prixLigne == null || qteCmd == null) return null;
        return prixLigne * qteCmd;
    }

    @Override
    public String toString() {
        return "LigneCommande{" + "numLC=" + numLC + ", qteCmd=" + qteCmd + ", prixLigne=" + prixLigne + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LigneCommande that = (LigneCommande) o;
        return Objects.equals(numLC, that.numLC);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numLC);
    }
}
