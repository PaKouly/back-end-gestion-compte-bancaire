package net.moooh.gestioncombank.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.moooh.gestioncombank.enums.AccountStatus;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class CompteDto {
    private long clientId;

    private double balance;

    private String  numCompte;

    private String devis= "CFA";
   private double tauxInteret;
    private double decouvert;
    private AccountStatus status;
    private Date creatDate= new Date();
}
