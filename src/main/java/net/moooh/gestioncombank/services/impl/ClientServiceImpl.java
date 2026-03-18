package net.moooh.gestioncombank.services.impl;

import net.moooh.gestioncombank.dto.ClientDto;
import net.moooh.gestioncombank.entities.Client;
import net.moooh.gestioncombank.repository.ClientRepository;
import net.moooh.gestioncombank.services.ClientService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    ClientServiceImpl(final ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    @Override
    public void addClient(ClientDto clientDto) {
        Client client= new Client();
        client.setName(clientDto.getName());
        client.setEmail(clientDto.getEmail());
        client.setPassword(clientDto.getPassword());
        client.setDateNaissance(clientDto.getDateNaissance());
        client.setUsername(clientDto.getUsername());
        client.setTelephone(clientDto.getTelephone());
        client.setAddress(clientDto.getAddress());
        this.clientRepository.save(client);
    }

    @Override
    public Client findClientById(long id) {
        return this.clientRepository.getReferenceById(id);
    }

    @Override
    public List<Client> findAllClients() {
        return this.clientRepository.findAll();
    }
}
