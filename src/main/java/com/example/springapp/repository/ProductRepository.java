package com.example.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springapp.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search by name containing keyword (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // Filter by category
    List<Product> findByCategory(String category);

    // Filter by in-stock
    List<Product> findByInStockTrue();
    
}
