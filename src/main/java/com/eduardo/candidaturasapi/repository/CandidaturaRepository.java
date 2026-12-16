package com.eduardo.candidaturasapi.repository;

import com.eduardo.candidaturasapi.model.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    // Faz a busca pela empresa
    List<Candidatura> findByEmpresa(String empresa);
}
