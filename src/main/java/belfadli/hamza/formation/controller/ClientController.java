package belfadli.hamza.formation.controller;

import belfadli.hamza.formation.entity.Client;
import belfadli.hamza.formation.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClientController {
    @Autowired
    private ClientService clientservice;

    @GetMapping("/Clients")
    public List<Client> findAllClients(){
        return clientservice.findAll();

    }
    @PostMapping("/Clients")
    public Client createClient(@RequestBody Client client){
        return this.clientservice.createClient(client);

    }
}
