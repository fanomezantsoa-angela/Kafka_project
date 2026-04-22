package com.example.Spring_TP1.Controller;

import com.example.Spring_TP1.Entity.Client;
import com.example.Spring_TP1.Service.ClientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;
import java.util.Optional;

@Controller
public class ClientController {
    private ClientService clientService;
    public  ClientController(ClientService clientService){
        this.clientService=clientService;
    }
    @GetMapping("/store/home")
    public ModelAndView home(){
       Iterable<Client> clients = clientService.ReadAllClient();


        var model = Map.of("clients", clients);
        return new ModelAndView("home", model);
    }
    @PostMapping("/CreateClient")
    public ModelAndView  CreateClient(@RequestParam String lastname, @RequestParam String firstname, @RequestParam String email, @RequestParam String password){

        clientService.CreateClient(lastname, firstname, email, password);

        var model = Map.of("response_registration", "Client created successfully" );
        return new ModelAndView("home", model);


    }
    @PostMapping("/Connexion")
    public RedirectView  Connexion(@RequestParam String email, @RequestParam String password, HttpSession session){


        try {
            Client client = clientService.GetClient(email, password);

            System.out.println("client trouvé");
            session.setAttribute("client", client);

            return new RedirectView("/commandes");

        } catch (RuntimeException e) {
            System.out.println("client non trouvé");
            return new RedirectView("/store/home");
        }


    }


}
