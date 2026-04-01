package net.moooh.gestioncombank.services.impl;

import net.moooh.gestioncombank.dto.CompteDto;
import net.moooh.gestioncombank.entities.Client;
import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.CompteCourant;
import net.moooh.gestioncombank.entities.CompteEpargne;
import net.moooh.gestioncombank.enums.AccountStatus;
import net.moooh.gestioncombank.repository.ClientRepository;
import net.moooh.gestioncombank.repository.CompteRepository;
import net.moooh.gestioncombank.services.CompteService;
import org.springframework.stereotype.Service;

import java.util.*;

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
        if(clientOpt.isPresent()&& (compteDto.getDecouvert()>0 && compteDto.getTauxInteret()==0)){
            CompteCourant compteCourant=new CompteCourant();
            compteCourant.setCreatDate(new Date());
            compteCourant.setBalance(compteDto.getBalance());
            compteCourant.setDecouvert(compteDto.getDecouvert());
            compteCourant.setClient(clientOpt.get());
            compteCourant.setDevis(compteDto.getDevis());
            compteCourant.setStatus(AccountStatus.ACTIVATED);
            compteCourant.setNumCompte(generatetNumCompte());
            this.compteRepository.save(compteCourant);
        }
        if(clientOpt.isPresent()&& (compteDto.getDecouvert()==0 && compteDto.getTauxInteret()>0)){
            CompteEpargne compteEpargne= new CompteEpargne();
            compteEpargne.setCreatDate(new Date());
            compteEpargne.setBalance(compteDto.getBalance());
            compteEpargne.setClient(clientOpt.get());
            compteEpargne.setDevis(compteDto.getDevis());
            compteEpargne.setStatus(AccountStatus.ACTIVATED);
            compteEpargne.setTauxInteret(compteDto.getTauxInteret());
            compteEpargne.setNumCompte(generatetNumCompte());
            this.compteRepository.save(compteEpargne);
        }

    }

    @Override
    public List<CompteEpargne> findAllCompteEpargnes() {
        List<CompteEpargne> listCompteEpargnes = new ArrayList<>();
        for(Compte compte:compteRepository.findAll()){
            if(compte instanceof CompteEpargne){
                listCompteEpargnes.add((CompteEpargne) compte);
            }
        }
        return listCompteEpargnes;
    }
//    public List<CompteEpargne> findAllCompteEpargnes(){
//        return this.compteRepository.findAllCompteEpargnes();
//    }

    @Override
    public List<Compte> findAllComptes() {
        return this.compteRepository.findAll();
    }

    @Override
    public List<CompteCourant> findAllCompteCourants() {
        List<CompteCourant> listCompteCourants = new ArrayList<>();
        for(Compte compte:compteRepository.findAll()){
            if (compte instanceof CompteCourant){
                listCompteCourants.add((CompteCourant) compte);
            }
        }
        return listCompteCourants;
    }
//    public List<CompteCourant> findAllCompteCourants(){
//        return this.compteRepository.findAllCompteCourants();
//    }

    @Override
    public Compte findCompteBynumCompte(String numCompte) {
        return this.compteRepository.findByNumCompte(numCompte).get();
    }

    @Override
    public boolean activeCompte(String numCompte) {
        Optional<Compte> compteOptional=compteRepository.findByNumCompte(numCompte);
        if(compteOptional.isPresent() && compteOptional.get().getStatus().equals(AccountStatus.SUSPENDED)){
            Compte compte = compteOptional.get();
            compte.setStatus(AccountStatus.ACTIVATED);
            this.compteRepository.save(compte);
            return true;
        }
        return false;
    }

    @Override
    public boolean deactiveCompte(String numCompte) {
        Optional<Compte> compteOptional=compteRepository.findByNumCompte(numCompte);
        if(compteOptional.isPresent() && compteOptional.get().getStatus().equals(AccountStatus.ACTIVATED)){
            Compte compte = compteOptional.get();
            compte.setStatus(AccountStatus.SUSPENDED);
            this.compteRepository.save(compte);
            return true;
        }
        return false;
    }

    private String generatetNumCompte() {
        Random random= new Random();
        StringBuilder stringBuilder= new StringBuilder();
        for(int i =0; i<4;i++){
            stringBuilder.append("0");
        }
        for(int i =0; i<4;i++){
            stringBuilder.append(random.nextInt(2));
        }
        for(int i =0; i<10;i++){
            stringBuilder.append(random.nextInt(10));
        }
        return stringBuilder.toString();
    }
}
