package net.moooh.gestioncombank.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.moooh.gestioncombank.enums.TypeOperation;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class OperationDto {
    long compteId;

    private double amount;

    private Date dateOperation;

    private TypeOperation typeOperation;

    private String numOperation;
}
