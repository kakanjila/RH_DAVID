package com.example.serving_web_content.controller;

import com.example.serving_web_content.model.Candidature;
import com.example.serving_web_content.repository.CandidatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/candidatures")
public class CandidatController {

    private final CandidatRepository candidatRepository;

    @Autowired
    public CandidatController(CandidatRepository candidatRepository) {
        this.candidatRepository = candidatRepository;
    }

    @GetMapping
    public String listCandidatures(Model model) {
        List<Candidature> candidatures = candidatRepository.findAll();
        model.addAttribute("candidatures", candidatures);
        return "liste";
    }

    
}