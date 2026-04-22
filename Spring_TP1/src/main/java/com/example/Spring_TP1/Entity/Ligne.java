package com.example.Spring_TP1.Entity;

import jakarta.persistence.*;

@Entity
public class Ligne {
    @GeneratedValue
    @Id
    private Long id;
    private String libelle;
    private Integer quantite;
    private Double prix;
    @ManyToOne
    @JoinColumn(name = "commande_id", referencedColumnName = "id")
    private Commande commande;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }


    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Commande getCommandes() {
        return commande;
    }

    public void setCommandes(Commande commandes) {
        this.commande = commandes;
    }

    public Ligne(Double prix, Integer quantite, String libelle, Commande commande) {
        this.prix = prix;
        this.quantite = quantite;
        this.libelle = libelle;
        this.commande = commande;
    }

    public Ligne() {
    }
}
