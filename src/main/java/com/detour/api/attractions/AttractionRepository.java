package com.detour.api.attractions;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AttractionRepository extends JpaRepository<Attraction, Long> {
    // 🔍 This tells Spring Boot to automatically generate: SELECT * FROM attractions WHERE region = ?
    List<Attraction> findByRegion(String region);
}