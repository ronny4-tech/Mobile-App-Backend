package com.detour.api.attractions;

import jakarta.persistence.*;

@Entity
@Table(name = "attractions")
public class Attraction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String region;
    private String rating;
    private String reviews;
    private String image; // Contains string pointers like 'kakum.jpg'
    private String description;
    private String category;
    private Double lat;
    private Double lng;
    private String price;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
    public String getReviews() { return reviews; }
    public void setReviews(String reviews) { this.reviews = reviews; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }
    public Double getLng() { return lng; }
    public void setLng(Double lng) { this.lng = lng; }
    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }
}