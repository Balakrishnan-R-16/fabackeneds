package com.example.springapp.service;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Florist;
import com.example.springapp.repository.FloristRepository;

@Service
public class FloristService {
    
    @Autowired
    private FloristRepository floristRepository;
    
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+91[0-9]{10}$");
    
    /**
     * Add a new florist application
     */
    public Florist addFlorist(Florist florist) throws IllegalArgumentException {
        // Validate phone number format
        if (!PHONE_PATTERN.matcher(florist.getPhoneNumber()).matches()) {
            throw new IllegalArgumentException("Phone Number must start with +91 and be exactly 13 characters");
        }
        
        // Check if phone number already exists
        if (floristRepository.existsByPhoneNumber(florist.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number already exists");
        }
        
        // Validate other fields
        validateFloristData(florist);
        
        return floristRepository.save(florist);
    }
    
    /**
     * Get all florist applications
     */
    public List<Florist> getAllFlorists() {
        return floristRepository.findAll();
    }
    
    /**
     * Find florist by ID
     */
    public Optional<Florist> getFloristById(Long id) {
        return floristRepository.findById(id);
    }
    
    /**
     * Find florist by phone number
     */
    public Optional<Florist> getFloristByPhoneNumber(String phoneNumber) {
        return floristRepository.findByPhoneNumber(phoneNumber);
    }
    
    /**
     * Update florist information
     */
    public Florist updateFlorist(Long id, Florist updatedFlorist) throws IllegalArgumentException {
        Optional<Florist> existingFlorist = floristRepository.findById(id);
        
        if (existingFlorist.isEmpty()) {
            throw new IllegalArgumentException("Florist not found with ID: " + id);
        }
        
        Florist florist = existingFlorist.get();
        
        // Update fields if provided
        if (updatedFlorist.getName() != null) {
            florist.setName(updatedFlorist.getName());
        }
        if (updatedFlorist.getFlowerSpecialties() != null) {
            florist.setFlowerSpecialties(updatedFlorist.getFlowerSpecialties());
        }
        if (updatedFlorist.getExperience() != null) {
            florist.setExperience(updatedFlorist.getExperience());
        }
        if (updatedFlorist.getStoreLocation() != null) {
            florist.setStoreLocation(updatedFlorist.getStoreLocation());
        }
        if (updatedFlorist.getPhoneNumber() != null) {
            // Validate new phone number
            if (!PHONE_PATTERN.matcher(updatedFlorist.getPhoneNumber()).matches()) {
                throw new IllegalArgumentException("Phone Number must start with +91 and be exactly 13 characters");
            }
            // Check if new phone number already exists (excluding current florist)
            Optional<Florist> existingPhone = floristRepository.findByPhoneNumber(updatedFlorist.getPhoneNumber());
            if (existingPhone.isPresent() && !existingPhone.get().getId().equals(id)) {
                throw new IllegalArgumentException("Phone number already exists");
            }
            florist.setPhoneNumber(updatedFlorist.getPhoneNumber());
        }
        
        validateFloristData(florist);
        return floristRepository.save(florist);
    }
    
    /**
     * Delete florist by ID
     */
    public boolean deleteFlorist(Long id) {
        if (floristRepository.existsById(id)) {
            floristRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    /**
     * Validate florist data
     */
    private void validateFloristData(Florist florist) throws IllegalArgumentException {
        if (florist.getName() == null || florist.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        
        if (florist.getName().length() < 2 || florist.getName().length() > 50) {
            throw new IllegalArgumentException("Name must be between 2 and 50 characters");
        }
        
        if (florist.getFlowerSpecialties() == null || florist.getFlowerSpecialties().trim().isEmpty()) {
            throw new IllegalArgumentException("Flower specialties are required");
        }
        
        if (florist.getExperience() == null || florist.getExperience().trim().isEmpty()) {
            throw new IllegalArgumentException("Experience is required");
        }
        
        if (florist.getStoreLocation() == null || florist.getStoreLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Store location is required");
        }
        
        if (florist.getPhoneNumber() == null || florist.getPhoneNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number is required");
        }
    }
}