package com.example.springapp.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springapp.model.Florist;

@Repository
public interface FloristRepository extends JpaRepository<Florist, Long> {
    
    // Custom method to find florist by phone number
    Optional<Florist> findByPhoneNumber(String phoneNumber);
    
    // Check if phone number already exists
    boolean existsByPhoneNumber(String phoneNumber);
}