package net.moooh.gestioncombank.controller;

import net.moooh.gestioncombank.dto.ClientDto;
import net.moooh.gestioncombank.entities.Client;
import net.moooh.gestioncombank.services.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/gestion")
@CrossOrigin("*")
public class ClientRestController {
    private final ClientService clientService;

    public ClientRestController(ClientService clientService) {
        this.clientService = clientService;
    }
    @PostMapping("/clients")
    public void createClient(@RequestBody ClientDto clientDto){
         this.clientService.addClient(clientDto);
    }
    @GetMapping("/clients")
    List<Client> findallClients() {
        return this.clientService.findAllClients();
    }
    @GetMapping("/clients/{id}")
    Client findClientById(@PathVariable("id") long id) {
        try {
            return this.clientService.findClientById(id);
        }catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
