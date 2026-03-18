package net.moooh.gestioncombank.services.impl;

import net.moooh.gestioncombank.dto.CompteDto;
import net.moooh.gestioncombank.entities.Client;
import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.CompteCourant;
import net.moooh.gestioncombank.entities.CompteEpargne;
import net.moooh.gestioncombank.repository.ClientRepository;
import net.moooh.gestioncombank.repository.CompteRepository;
import net.moooh.gestioncombank.services.CompteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompteServiceImpl implements CompteService {
    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;

    public CompteServiceImpl(CompteRepository compteRepository, ClientRepository clientRepository) {
        this.compteRepository = compteRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public void createCompte(CompteDto compteDto) {
        Optional<Client> clientOpt = clientRepository.findById(compteDto.getClientId());

    }

    @Override
    public List<CompteEpargne> findAllCompteEpargnes() {
        return List.of();
    }

    @Override
    public List<Compte> findAllComptes() {
        return List.of();
    }

    @Override
    public List<CompteCourant> findAllCompteCourants() {
        return List.of();
    }

    @Override
    public Compte findCompteBynumCompte(String numCompte) {
        return this.compteRepository.findByNumCompte(numCompte).get();
    }
}
