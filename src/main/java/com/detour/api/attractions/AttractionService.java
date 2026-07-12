package com.detour.api.attractions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttractionService {

    @Autowired
    private AttractionRepository attractionRepository;

    // Fetches every single attraction in the database for your main feed
    public List<Attraction> getAllAttractions() {
        return attractionRepository.findAll();
    }

    // Filters attractions by region (this will turn green now!)
    public List<Attraction> getAttractionsByRegion(String region) {
        return attractionRepository.findByRegion(region);
    }
}