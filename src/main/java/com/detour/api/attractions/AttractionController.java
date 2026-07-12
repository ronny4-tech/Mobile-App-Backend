package com.detour.api.attractions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attractions")
@CrossOrigin(origins = "*") // Crucial for your React Native phone connections!
public class AttractionController {

    @Autowired
    private AttractionRepository attractionRepository;

    @GetMapping
    public List<Attraction> getAllAttractions() {
        return attractionRepository.findAll(); // Fetches everything from PostgreSQL instantly!
    }
}