package net.moooh.gestioncombank.services;

import net.moooh.gestioncombank.dto.OperationDto;
import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.Operation;

import java.util.List;

public interface OperationService {
    Compte effectuerVersement(String numCompte, double montant);
    Compte effectuerRetrait(String numCompte, double montant);
    List<Operation> findByClientNumCompte(String  numCompte);
    Compte Virement(String numCompteSource, String numCompteDestination, double montant);
}
