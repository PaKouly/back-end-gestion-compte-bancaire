package net.moooh.gestioncombank.repository;

import jakarta.transaction.Transactional;
import net.moooh.gestioncombank.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface ClientRepository extends JpaRepository<Client, Long> {
}
