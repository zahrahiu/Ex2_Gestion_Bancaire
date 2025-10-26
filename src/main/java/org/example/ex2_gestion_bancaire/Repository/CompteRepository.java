package org.example.ex2_gestion_bancaire.Repository;

import org.example.ex2_gestion_bancaire.Entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte,Long> {
}
