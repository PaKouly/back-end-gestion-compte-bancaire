package net.moooh.gestioncombank.repository;

import jakarta.transaction.Transactional;
import net.moooh.gestioncombank.entities.Compte;
import net.moooh.gestioncombank.entities.CompteCourant;
import net.moooh.gestioncombank.entities.CompteEpargne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public interface CompteRepository extends JpaRepository<Compte, Long> {

    @Query("SELECT c FROM CompteCourant c")
    List<CompteCourant> findAllCompteCourants();

    @Query("SELECT c FROM CompteEpargne c")
    List<CompteEpargne> findAllCompteEpargnes();
    Optional<Compte> findByNumCompte(@Param("numCompte") String numCompte);
}
