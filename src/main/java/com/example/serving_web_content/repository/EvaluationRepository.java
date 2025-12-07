package com.example.serving_web_content.repository;


// import com.example.serving_web_content.model.Annonce;

// import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

// import java.time.LocalDateTime;
import java.util.List;

// import org.springframework.web.bind.annotation.RequestParam;
import com.example.serving_web_content.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    // List<Evaluation> findByEntretienId(Long entretienId);
    Optional<Evaluation> findTopByEntretienIdOrderByDateEvaluationDesc(Long entretienId);

      Optional<Evaluation> findByEntretien(Entretien entretien);
    List<Evaluation> findByEntretienCandidature(Candidature candidature);

    // Optional<Evaluation> findByIdEntretien(Long idEntretien);

    
    @Query("SELECT e FROM Evaluation e WHERE e.entretien.id = :entretienId")
    Optional<Evaluation> findFirstByEntretienId(@Param("entretienId") Long entretienId);


     @Query(value = "SELECT * FROM evaluation WHERE id_entretien = :entretienId", nativeQuery = true)
    List<Evaluation> findByEntretienId(@Param("entretienId") Long entretienId);
}