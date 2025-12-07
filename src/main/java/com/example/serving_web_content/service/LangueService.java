package com.example.serving_web_content.service;
import com.example.serving_web_content.model.Langue;
import com.example.serving_web_content.repository.LangueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LangueService {

    @Autowired
    private LangueRepository langueRepository;

    public List<Langue> getAllLangues(){
        return langueRepository.findAll();
    }
    
}
