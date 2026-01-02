package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "Components")
public class Component implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSerie;
    private String unite;
    private Double qte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id")
    private Produit produit;

    public Component() {}

    public Component(Long idSerie, String unite, Double qte) {
        this.idSerie = idSerie;
        this.unite = unite;
        this.qte = qte;
    }

    public Long getIdSerie() { return idSerie; }
    public void setIdSerie(Long idSerie) { this.idSerie = idSerie; }
    public String getUnite() { return unite; }
    public void setUnite(String unite) { this.unite = unite; }
    public Double getQte() { return qte; }
    public void setQte(Double qte) { this.qte = qte; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    @Override
    public String toString() { return "Component{" + "idSerie=" + idSerie + ", qte=" + qte + '}'; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Component component = (Component) o;
        return Objects.equals(idSerie, component.idSerie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSerie);
    }
}
