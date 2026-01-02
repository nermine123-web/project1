package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Produits")
public class Produit implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numPd;
    private String type; // poisson, autre
    private Double prixu;
    private LocalDate dateProduction;
    private String etat; // frais, surgelé, vivant

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "espece_id")
    private Espece espece;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Component> components = new ArrayList<>();

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Multimedia> multimedias = new ArrayList<>();

    public Produit() {}

    public Produit(Long numPd) { this.numPd = numPd; }

    public Long getNumPd() { return numPd; }
    public void setNumPd(Long numPd) { this.numPd = numPd; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getPrixu() { return prixu; }
    public void setPrixu(Double prixu) { this.prixu = prixu; }
    public LocalDate getDateProduction() { return dateProduction; }
    public void setDateProduction(LocalDate dateProduction) { this.dateProduction = dateProduction; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public Espece getEspece() { return espece; }
    public void setEspece(Espece espece) { this.espece = espece; }

    public List<Component> getComponents() { return components; }
    public void setComponents(List<Component> components) { this.components = components; }
    public void addComponent(Component c) { if (c != null) components.add(c); }

    public List<Multimedia> getMultimedias() { return multimedias; }
    public void setMultimedias(List<Multimedia> multimedias) { this.multimedias = multimedias; }
    public void addMultimedia(Multimedia m) { if (m != null) multimedias.add(m); }

    @Override
    public String toString() {
        return "Produit{" + "numPd=" + numPd + ", type='" + type + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produit produit = (Produit) o;
        return Objects.equals(numPd, produit.numPd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numPd);
    }
}
