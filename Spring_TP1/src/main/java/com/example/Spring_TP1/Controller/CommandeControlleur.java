package com.example.Spring_TP1.Controller;

import com.example.Spring_TP1.Entity.Commande;
import com.example.Spring_TP1.Entity.Ligne;
import com.example.Spring_TP1.Service.CommandeService;
import com.example.Spring_TP1.Service.LigneService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;
import java.util.Optional;

@Controller
public class CommandeControlleur {
    private CommandeService commandeService;
    private LigneService ligneService;
    public CommandeControlleur(CommandeService commandeService, LigneService ligneService ){
        this.commandeService= commandeService;
        this.ligneService = ligneService;
    }
    @GetMapping("/commandes")
    public ModelAndView home(HttpSession session) {

        Iterable<Commande> commandes = commandeService.ReadAllCommandes();
        Iterable<Ligne> lignes = ligneService.ReadAllLigne();

        Commande commandeSession =
                (Commande) session.getAttribute("commandeSession");

        ModelAndView mv = new ModelAndView("Commande");
        mv.addObject("commandes", commandes);
        mv.addObject("lignes", lignes);              // ✅ HERE
        mv.addObject("commandeSession", commandeSession);

        return mv;
    }
    @PostMapping("/CreateCommande")
    public RedirectView CreateCommande(){
        commandeService.CreateCommande();

        return new RedirectView("commandes");


    }


    @GetMapping("/commande/{id}")
    public ModelAndView commandeDetails(@PathVariable Long id) {

        Commande commande = commandeService.findById(id);
        var model= Map.of("commande", commande);
        return new ModelAndView("impression",
                 model);
    }


    @PostMapping("/validerCommande")
    public RedirectView validerCommande(@RequestParam Long commandeId) {

        System.out.println("valider");

        commandeService.validerCommande(commandeId);

        return new RedirectView("/commandes");
    }

}
