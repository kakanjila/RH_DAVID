package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiplomeRepository extends JpaRepository<Diplome, Long> {
    List<Diplome> findAll();

    Optional<Diplome> findById(Long id);

    Optional<Diplome> findByBrancheNomContainingIgnoreCase(String nomBranche);
}