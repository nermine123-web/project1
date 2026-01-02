package com.example.demo.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "Multimedias")
public class Multimedia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long refMultimedia;
    private String adresse;
    private String typeRef; // image, video, autre

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id")
    private Produit produit; // référence vers le produit possesseur

    public Multimedia() {}

    public Multimedia(Long refMultimedia, String adresse, String typeRef) {
        this.refMultimedia = refMultimedia;
        this.adresse = adresse;
        this.typeRef = typeRef;
    }

    public Long getRefMultimedia() { return refMultimedia; }
    public void setRefMultimedia(Long refMultimedia) { this.refMultimedia = refMultimedia; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getTypeRef() { return typeRef; }
    public void setTypeRef(String typeRef) { this.typeRef = typeRef; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    @Override
    public String toString() { return "Multimedia{" + "ref=" + refMultimedia + ", adresse='" + adresse + '\'' + '}'; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Multimedia that = (Multimedia) o;
        return Objects.equals(refMultimedia, that.refMultimedia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(refMultimedia);
    }
}
