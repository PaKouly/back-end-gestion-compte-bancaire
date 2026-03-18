package net.moooh.gestioncombank.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import net.moooh.gestioncombank.enums.AccountStatus;

import java.io.Serializable;
import java.util.Date;

@Entity
@Data
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="type",
        discriminatorType = DiscriminatorType.INTEGER)
@JsonIgnoreProperties({"hibernateLazyInitializer"})
public abstract class Compte implements Serializable {
     @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Column(nullable=false)
    private double balance;
    @Column(nullable=false)
    private String  numCompte;
    @Column(nullable=false)
    private String devis= "CFA";
    @Column(nullable=false)
    private AccountStatus status;
    private Date creatDate= new Date();
    @ManyToOne
    private Client client;
}
