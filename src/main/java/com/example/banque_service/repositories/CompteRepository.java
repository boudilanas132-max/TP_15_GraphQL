
package com.example.banque_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.banque_service.entities.Compte;

public interface CompteRepository extends JpaRepository<Compte, Long> {

    @Query("SELECT COALESCE(SUM(c.solde), 0) FROM Compte c")
    double sumSoldes();
}