package com.example.serving_web_content.repository.rh;

import com.example.serving_web_content.model.rh.Presence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PresenceRepository extends JpaRepository<Presence, Long> {
    List<Presence> findByTypeIn(List<String> types);

    long countByProfilIdAndType(Long profilId, String type);
}
