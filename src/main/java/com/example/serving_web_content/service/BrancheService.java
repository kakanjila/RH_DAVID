package com.example.serving_web_content.service;


import com.example.serving_web_content.model.Branche;
import com.example.serving_web_content.repository.BrancheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrancheService {

    @Autowired
    private BrancheRepository brancheRepository;

    public List<Branche> getAllBranches() {
        return brancheRepository.findAll();
    }

    public Branche getBrancheById(Long id) {
        return brancheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branche non trouvée"));
    }
}