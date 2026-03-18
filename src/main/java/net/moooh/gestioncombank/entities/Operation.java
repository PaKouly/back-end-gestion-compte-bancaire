package net.moooh.gestioncombank.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.moooh.gestioncombank.enums.TypeOperation;

import java.io.Serializable;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Operation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    @Column(nullable=false)
    private double amount;
    @Column(nullable=false)
    private Date dateOperation;
    @Column(nullable=false)
    private TypeOperation typeOperation;
    @Column(nullable=false)
    private String numOperation;
    @ManyToOne
    private Compte compte;

}
