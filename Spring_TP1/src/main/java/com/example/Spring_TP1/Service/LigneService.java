package com.example.Spring_TP1.Service;


import com.example.Spring_TP1.Entity.Commande;
import com.example.Spring_TP1.Entity.CommandeRepo;
import com.example.Spring_TP1.Entity.Ligne;
import com.example.Spring_TP1.Entity.LigneRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class LigneService {
    @Autowired
    private LigneRepo ligneRepo;
@Autowired
    private CommandeRepo commandeRepo;
    public void CreateLigne(String libelle, int quantite, double prix, Long idCommande) {

        Commande commande = commandeRepo.findById(idCommande)
                .orElseThrow(() -> new RuntimeException("Commande not found"));

        Ligne ligne = new Ligne();
        ligne.setLibelle(libelle);
        ligne.setQuantite(quantite);
        ligne.setPrix(prix);
        ligne.setCommandes(commande); // 🔥 LINK HERE

        ligneRepo.save(ligne);
    }
    public Iterable<Ligne> ReadAllLigne(){
        return ligneRepo.findAll();
    }
    public void deleteLigne(Long id){

        ligneRepo.deleteById(id);
    }
}
