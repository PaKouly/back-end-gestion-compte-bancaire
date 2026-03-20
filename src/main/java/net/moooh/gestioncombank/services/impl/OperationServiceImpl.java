package net.moooh.gestioncombank.services.impl;

import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.Operation;
import net.moooh.gestioncombank.enums.AccountStatus;
import net.moooh.gestioncombank.enums.TypeOperation;
import net.moooh.gestioncombank.repository.CompteRepository;
import net.moooh.gestioncombank.repository.OperationRepository;
import net.moooh.gestioncombank.services.OperationService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OperationServiceImpl implements OperationService {
    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;

    public OperationServiceImpl(CompteRepository compteRepository, OperationRepository operationRepository) {
        this.compteRepository = compteRepository;
        this.operationRepository = operationRepository;
    }


    @Override
    public Compte effectuerVersement(String numCompte, double montant) {
        Optional<Compte> compteOptional=compteRepository.findByNumCompte(numCompte);
        if(compteOptional.isPresent()){
            Compte compte= compteOptional.get();
            if (compte.getStatus().equals(AccountStatus.ACTIVATED)){
                compte.setBalance(compte.getBalance() + montant);
                Operation operation = new Operation();
                operation.setDateOperation(new Date());
                operation.setAmount(montant);
                operation.setCompte(compte);
                operation.setTypeOperation(TypeOperation.CREDIT);
                operation.setNumOperation(generateNumOp());
                this.operationRepository.save(operation);

                return this.compteRepository.save(compte);
            }
        }else {
            throw   new RuntimeException("Le Compté est bloqué.");
        }
        return null;

    }


    @Override
    public Compte effectuerRetrait(String numCompte, double montant) {
        Optional<Compte> compteOptional=compteRepository.findByNumCompte(numCompte);
        if(compteOptional.isPresent()){
            Compte compte= compteOptional.get();
            if (compte.getStatus().equals(AccountStatus.ACTIVATED)){
                if (compte.getBalance() > montant){
                    compte.setBalance(compte.getBalance() - montant);
                    compte = compteRepository.save(compte);
                    Operation operation = new Operation();
                    operation.setDateOperation(new Date());
                    operation.setAmount(montant);
                    operation.setCompte(compte);
                    operation.setTypeOperation(TypeOperation.DEBIT);
                    operation.setNumOperation(generateNumOp());
                    this.operationRepository.save(operation);
                }else {
                    throw new RuntimeException("Solde insuffisant");
                }
            }else {
                throw new RuntimeException("Le compte est bloqué, Opération Impossible");
            }
            return  compte;
        }
        return null;
    }

    @Override
    public List<Operation> findByClientNumCompte(String numCompte) {
        List<Operation> list =  new ArrayList<>();
        for(Operation o:this.operationRepository.findAll()){
            if(o.getCompte().getNumCompte().equals(numCompte)){
                list.add(o);
            }
        }
        return list;
    }

    @Override
    public Compte Virement(String numCompteSource, String numCompteDestination, double montant) {
        Compte compte = effectuerRetrait(numCompteSource, montant);
        if (compte != null) {
            return effectuerVersement(numCompteDestination, montant);
        }
        return null;
    }

    private String generateNumOp() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 2; i++) {
            sb.append("0");
        }
        for (int i = 0; i < 3; i++) {
            sb.append(random.nextInt(2));
        }
        for (int i = 0; i < 3; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

}
