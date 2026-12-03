
package com.example.banque_service.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.banque_service.entities.Compte;
import com.example.banque_service.entities.CompteRequest;
import com.example.banque_service.repositories.CompteRepository;

@Controller
public class CompteControllerGraphQL {

    private final CompteRepository compteRepository;

    public CompteControllerGraphQL(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @QueryMapping
    public List<Compte> allComptes() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Compte " + id + " not found"));
    }

    @MutationMapping
    public Compte saveCompte(@Argument("compte") CompteRequest request) {
        Compte compte = new Compte();
        compte.setSolde(request.getSolde());
        compte.setDateCreation(request.getDateCreation());
        compte.setType(request.getType());

        return compteRepository.save(compte);
    }

    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count();
        double sum = compteRepository.sumSoldes();
        double average = count > 0 ? sum / count : 0;

        return Map.of(
            "count", (int) count,
            "sum", sum,
            "average", average
        );
    }
}
