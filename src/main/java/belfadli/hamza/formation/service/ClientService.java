package belfadli.hamza.formation.service;

import belfadli.hamza.formation.entity.Client;
import belfadli.hamza.formation.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public List<Client> findAll(){
        return this.clientRepository.findAll();

    }

    public Client createClient(Client client) {
        return this.clientRepository.save(client);
    }
}
