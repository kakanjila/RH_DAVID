package com.example.serving_web_content.repository;
// import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.model.Langue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// import java.util.List;
import java.util.Optional;

@Repository
public interface LangueRepository extends JpaRepository<Langue, Long> {

    Optional <Langue> findByNom(String langues);

    Optional<Langue> findByNomContainingIgnoreCase(String nom);
}
