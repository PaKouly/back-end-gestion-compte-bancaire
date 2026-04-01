package net.moooh.gestioncombank.services;

import net.moooh.gestioncombank.dto.CompteDto;
import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.CompteCourant;
import net.moooh.gestioncombank.entities.CompteEpargne;

import java.util.List;

public interface CompteService {
    void createCompte(CompteDto compteDto);
    List<CompteEpargne> findAllCompteEpargnes();
    List<Compte> findAllComptes();
    List<CompteCourant> findAllCompteCourants();
    Compte findCompteBynumCompte(String numCompte);
    boolean activeCompte(String numCompte);
    boolean deactiveCompte(String numCompte);

}
