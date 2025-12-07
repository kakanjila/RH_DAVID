package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.repository.DiplomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DiplomeService {

    @Autowired
    private DiplomeRepository diplomeRepository;

    // Récupérer tous les diplômes
    public List<Diplome> getAllDiplomes() {
        return diplomeRepository.findAll();
    }

    // Récupérer un diplôme par ID
    public Optional getDiplomeById(Long id) {
        Optional diplome = diplomeRepository.findById(id);
        return diplome; // Retourne null si le diplôme n'existe pas
    }
}