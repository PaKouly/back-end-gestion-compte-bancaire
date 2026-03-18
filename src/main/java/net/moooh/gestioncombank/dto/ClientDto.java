package net.moooh.gestioncombank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientDto {
    private String name;
    private String username;
    private String password;
    private String email;
    private String telephone;
    private Date dateNaissance;
    private String address;
}
