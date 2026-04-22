package com.example.Spring_TP1.Controller;

import com.example.Spring_TP1.Entity.Commande;
import com.example.Spring_TP1.Entity.Ligne;
import com.example.Spring_TP1.Service.CommandeService;
import com.example.Spring_TP1.Service.LigneService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;
@Controller
public class LigneController {
    private LigneService ligneService;
    private CommandeService commandeService;
    public LigneController(LigneService ligneService, CommandeService commandeService){
        this.ligneService = ligneService;
        this.commandeService = commandeService;
    }
    @GetMapping("/commandes_lignes")
    public ModelAndView commandes() {

        Iterable<Commande> commandes = commandeService.ReadAllCommandes();
        Iterable<Ligne> lignes = ligneService.ReadAllLigne();

        var model = Map.of(
                "commandes", commandes,
                "lignes", lignes
        );

        return new ModelAndView("Commande", model);
    }
    @PostMapping("/CreateLigne")
    public RedirectView CreateCommande( @RequestParam String libelle,
                                        @RequestParam int quantite,
                                        @RequestParam double prix,
                                        @RequestParam Long id_commande){
        ligneService.CreateLigne(libelle, quantite,prix, id_commande);

        return new RedirectView("commandes_lignes");


    }
    @PostMapping("/deleteLigne")
    public RedirectView DeleteLigne(@RequestParam Long ligne_id){

        ligneService.deleteLigne(ligne_id);

        return new RedirectView("commandes");


    }
}
