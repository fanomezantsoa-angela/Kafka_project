package com.example.Spring_TP1.Service;

import com.example.Spring_TP1.DTO.Commande_Event;
import com.example.Spring_TP1.Entity.Commande;
import com.example.Spring_TP1.Entity.CommandeRepo;
import com.example.Spring_TP1.Entity.Ligne;
import com.example.Spring_TP1.Producer.OrderKafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class CommandeService {
    private final OrderKafkaProducer kafkaProducer;
    private final  LigneService ligneService;
    public CommandeService(OrderKafkaProducer kafkaProducer, LigneService ligneService){
        this.ligneService=ligneService;
        this.kafkaProducer=kafkaProducer;

    }
    @Autowired
    private CommandeRepo commandeRepo;
    public void CreateCommande(){
        Commande commande = new Commande();
        commandeRepo.save(commande);

    }
    public Iterable<Commande> ReadAllCommandes(){
        return commandeRepo.findAll();
    }

   public Commande findById(Long id) {
        return commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found"));
    }
    @Transactional
    public void validerCommande(Long commandeId) {
        System.out.println(commandeId);
        Commande commande = findById(commandeId);

        // change status
       System.out.println("oooo");


        Set<Ligne> lignes = commande.getLignes();




        for (Ligne ligne : lignes) {

            Commande_Event event = new Commande_Event(
                  ligne.getId(),
                    ligne.getQuantite()
            );

            kafkaProducer.sendOrderValidated(event);
        }
    }
}
