package net.moooh.gestioncombank.services;

import net.moooh.gestioncombank.dto.ClientDto;
import net.moooh.gestioncombank.entities.Client;

import java.util.List;

public interface ClientService {
    void addClient(ClientDto clientDto);
    Client findClientById(long id);
    List<Client> findAllClients();

}
