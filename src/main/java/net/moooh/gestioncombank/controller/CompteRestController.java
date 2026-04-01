package net.moooh.gestioncombank.controller;

import net.moooh.gestioncombank.dto.CompteDto;

import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.CompteCourant;
import net.moooh.gestioncombank.entities.CompteEpargne;
import net.moooh.gestioncombank.services.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/gestion")
@CrossOrigin("*")
public class CompteRestController {
    private final CompteService compteService;

    public CompteRestController(CompteService compteService) {
        this.compteService = compteService;
    }

    @PostMapping("/comptes")
    public void createCompte(@RequestBody CompteDto compteDto){
        this.compteService.createCompte(compteDto);
    }

    @GetMapping("/comptes/type/{type}")
    List<?> findAll(@PathVariable("type") String type){
        if (type.equals("CC")) {
           return this.compteService.findAllCompteCourants();
        }
        if (type.equals("CE")) {
            return this.compteService.findAllCompteEpargnes();
        }
        return null;
    }

    @GetMapping("/comptes/courants")
    public List<CompteCourant> getCompteCourants() {
        return compteService.findAllCompteCourants();
    }

    @GetMapping("/comptes/epargnes")
    public List<CompteEpargne> getCompteEpargnes() {
        return compteService.findAllCompteEpargnes();
    }

    @GetMapping("/comptes/{numCompte}/{type}")
    ResponseEntity<?> findCompte(@PathVariable("numCompte") String numCompte, @PathVariable("type") String type){
        Compte compte= this.compteService.findCompteBynumCompte(numCompte);
        if (type.equals("CC")&& (compte instanceof CompteCourant)) {
            return ResponseEntity.ok((CompteCourant)compte);
        }
        if (type.equals("CE")&& (compte instanceof CompteEpargne)) {
            return ResponseEntity.ok((CompteEpargne)compte);
        }
        return null;
    }

    @GetMapping("/comptes/active/{numCompte}")
    boolean activeCompte(@PathVariable("numCompte") String numCompte) {
        this.compteService.activeCompte(numCompte);
        return true;
    }

    @GetMapping("/comptes/suspendre/{numCompte}")
    boolean suspendreCompte(@PathVariable("numCompte") String numCompte) {
        this.compteService.deactiveCompte(numCompte);
        return true;
    }

}
