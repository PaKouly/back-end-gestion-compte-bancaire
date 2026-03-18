package net.moooh.gestioncombank.repository;

import jakarta.transaction.Transactional;
import net.moooh.gestioncombank.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Transactional
public interface CompteRepository extends JpaRepository<Compte, Long> {

    Optional<Compte> findByNumCompte(@Param("numCompte") String numCompte);
}
