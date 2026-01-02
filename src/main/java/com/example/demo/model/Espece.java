package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Especes")
public class Espece implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEspece;
    private String designation;
    private String famille; // facultatif

    @OneToMany(mappedBy = "espece", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Produit> produits = new ArrayList<>();

    public Espece() {}

    public Espece(Long idEspece, String designation) {
        this.idEspece = idEspece;
        this.designation = designation;
    }

    public Long getIdEspece() { return idEspece; }
    public void setIdEspece(Long idEspece) { this.idEspece = idEspece; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public String getFamille() { return famille; }
    public void setFamille(String famille) { this.famille = famille; }

    public List<Produit> getProduits() { return produits; }
    public void setProduits(List<Produit> produits) { this.produits = produits; }
    public void addProduit(Produit p) { if (p != null) produits.add(p); }

    @Override
    public String toString() { return "Espece{" + "id=" + idEspece + ", des='" + designation + '\'' + '}'; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Espece espece = (Espece) o;
        return Objects.equals(idEspece, espece.idEspece);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEspece);
    }
}
