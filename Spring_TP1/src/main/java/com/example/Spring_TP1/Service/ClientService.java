package com.example.Spring_TP1.Service;

import com.example.Spring_TP1.Entity.Client;
import com.example.Spring_TP1.Entity.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;
    public void CreateClient(String lastname, String firstname, String email, String password){
        Client client = new Client(lastname, firstname, email, password);
        clientRepository.save(client);
    }

    public Iterable<Client> ReadAllClient(){
        return clientRepository.findAll();
    }
    public Client GetClient(String email, String password){
        return clientRepository.ClientFindByEmail(email, password);
    }



}
