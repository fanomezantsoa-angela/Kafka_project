package com.example.Spring_TP1.DTO;

public class Commande_Event {
    private Long produitId;
    private int quantite;


    public Commande_Event() {}
    public Commande_Event(Long  produitId, int quantite) {
        this.produitId = produitId;
        this.quantite = quantite;
    }

    public Long getProduitId() { return  produitId; }
    public void setProduitId(Long  produitId) { this.produitId = produitId; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}
