package com.example.Spring_TP1.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Commande {
    @GeneratedValue
    @Id
    private Long id;

    private LocalDate date_commande;



    @OneToMany(mappedBy = "commande",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<Ligne> lignes = new HashSet<>();
    @ManyToOne
    @JoinColumn(name = "client_id", referencedColumnName = "id")
    private Client client;
    public Commande() {
    }

    @PrePersist
    public void setDateOnCreate() {
        this.date_commande = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Ligne> getLignes() {
        return lignes;
    }

    public void setLignes(Set<Ligne> lignes) {
        this.lignes = lignes;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public LocalDate getDate_commande() {
        return date_commande;
    }

    public void setDate_commande(LocalDate date_commande) {
        this.date_commande = date_commande;
    }
}
