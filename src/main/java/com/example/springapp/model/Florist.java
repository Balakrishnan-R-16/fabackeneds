package com.example.springapp.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "florists")
public class Florist {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false)
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;
    
    @Column(name = "flower_specialties", nullable = false, columnDefinition = "TEXT")
    @NotBlank(message = "Flower specialties are required")
    private String flowerSpecialties;
    
    @Column(name = "experience", nullable = false)
    @NotBlank(message = "Experience is required")
    private String experience;
    
    @Column(name = "store_location", nullable = false)
    @NotBlank(message = "Store location is required")
    private String storeLocation;
    
    @Column(name = "phone_number", nullable = false, unique = true)
    @Pattern(regexp = "^\\+91[0-9]{10}$", message = "Phone Number must start with +91 and be exactly 13 characters")
    private String phoneNumber;
    
    // Default constructor
    public Florist() {}
    
    // Constructor with parameters
    public Florist(String name, String flowerSpecialties, String experience, String storeLocation, String phoneNumber) {
        this.name = name;
        this.flowerSpecialties = flowerSpecialties;
        this.experience = experience;
        this.storeLocation = storeLocation;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getFlowerSpecialties() {
        return flowerSpecialties;
    }
    
    public void setFlowerSpecialties(String flowerSpecialties) {
        this.flowerSpecialties = flowerSpecialties;
    }
    
    public String getExperience() {
        return experience;
    }
    
    public void setExperience(String experience) {
        this.experience = experience;
    }
    
    public String getStoreLocation() {
        return storeLocation;
    }
    
    public void setStoreLocation(String storeLocation) {
        this.storeLocation = storeLocation;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public String toString() {
        return "Florist{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", flowerSpecialties='" + flowerSpecialties + '\'' +
                ", experience='" + experience + '\'' +
                ", storeLocation='" + storeLocation + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}