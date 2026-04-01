package net.moooh.gestioncombank.controller;

import net.moooh.gestioncombank.dto.OperationDto;
import net.moooh.gestioncombank.entities.Operation;
import net.moooh.gestioncombank.services.OperationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/gestion")
@CrossOrigin("*")
public class OperationRestController {
    private final OperationService operationService;

    public OperationRestController(OperationService operationService) {
        this.operationService = operationService;
    }
    @PostMapping("/operations/versements")
    public void versements(@RequestBody OperationDto dto) {
        operationService.effectuerVersement(dto.getNumCompte(), dto.getAmount());
    }
    @PostMapping("/operations/retraits")
    public void retraits(@RequestBody OperationDto dto) {
        operationService.effectuerRetrait(dto.getNumCompte(), dto.getAmount());
    }

    @PostMapping("/operations/virements")
    public void virements(
            @RequestBody OperationDto dto) {
        operationService.Virement(dto.getNumCompteSource(), dto.getNumCompteDestination(), dto.getAmount());
    }

    @GetMapping("/operations/client/{numCompte}")
    List<Operation> findAllOperationByClient(@PathVariable("numCompte") String numCompte) {
        return this.operationService.findByClientNumCompte(numCompte);
    }

}
