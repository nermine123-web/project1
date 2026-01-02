package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Commandes")
public class Commande implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numCmd;
    private LocalDate dateCmd;
    private LocalDate dateLivraisonPrevue;
    private LocalDate dateLivraisonEffectif;
    private String lieuLivraison;
    private String typeEmballage;
    private String etatCmd;
    private Double remise;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignes = new ArrayList<>();

    public Commande() {}

    public Commande(Long numCmd) { this.numCmd = numCmd; }

    public Long getNumCmd() { return numCmd; }
    public void setNumCmd(Long numCmd) { this.numCmd = numCmd; }
    public LocalDate getDateCmd() { return dateCmd; }
    public void setDateCmd(LocalDate dateCmd) { this.dateCmd = dateCmd; }
    public LocalDate getDateLivraisonPrevue() { return dateLivraisonPrevue; }
    public void setDateLivraisonPrevue(LocalDate dateLivraisonPrevue) { this.dateLivraisonPrevue = dateLivraisonPrevue; }
    public LocalDate getDateLivraisonEffectif() { return dateLivraisonEffectif; }
    public void setDateLivraisonEffectif(LocalDate dateLivraisonEffectif) { this.dateLivraisonEffectif = dateLivraisonEffectif; }
    public String getLieuLivraison() { return lieuLivraison; }
    public void setLieuLivraison(String lieuLivraison) { this.lieuLivraison = lieuLivraison; }
    public String getTypeEmballage() { return typeEmballage; }
    public void setTypeEmballage(String typeEmballage) { this.typeEmballage = typeEmballage; }
    public String getEtatCmd() { return etatCmd; }
    public void setEtatCmd(String etatCmd) { this.etatCmd = etatCmd; }
    public Double getRemise() { return remise; }
    public void setRemise(Double remise) { this.remise = remise; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<LigneCommande> getLignes() { return lignes; }
    public void setLignes(List<LigneCommande> lignes) { this.lignes = lignes; }

    public void addLigne(LigneCommande l) {
        if (l != null) lignes.add(l);
    }

    @Override
    public String toString() {
        return "Commande{" + "numCmd=" + numCmd + ", dateCmd=" + dateCmd + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Commande commande = (Commande) o;
        return Objects.equals(numCmd, commande.numCmd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numCmd);
    }
}
