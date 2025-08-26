package com.example.springapp.controller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springapp.model.Florist;
import com.example.springapp.service.FloristService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "https://florist-application-aogl.vercel.app/", allowCredentials = "true")
@RequestMapping("/api")
public class FloristController {
    
    @Autowired
    private FloristService floristService;
    
    /**
     * Submit a new florist application
     */
    @PostMapping("/addFlorist")
    public ResponseEntity<?> addFlorist(@Valid @RequestBody Florist florist) {
        try {
            Florist savedFlorist = floristService.addFlorist(florist);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Florist application submitted successfully");
            response.put("data", savedFlorist);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Internal server error: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Retrieve all florist applications
     */
    @GetMapping("/getAllFlorists")
    public ResponseEntity<?> getAllFlorists() {
        try {
            List<Florist> florists = floristService.getAllFlorists();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", florists);
            response.put("count", florists.size());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Failed to retrieve florists: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Get florist by ID
     */
    @GetMapping("/florist/{id}")
    public ResponseEntity<?> getFloristById(@PathVariable Long id) {
        try {
            Optional<Florist> florist = floristService.getFloristById(id);
            if (florist.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", florist.get());
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "Florist not found with ID: " + id);
                return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Failed to retrieve florist: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Update florist information
     */
    @PutMapping("/florist/{id}")
    public ResponseEntity<?> updateFlorist(@PathVariable Long id, @Valid @RequestBody Florist florist) {
        try {
            Florist updatedFlorist = floristService.updateFlorist(id, florist);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Florist updated successfully");
            response.put("data", updatedFlorist);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Internal server error: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Delete florist by ID
     */
    @DeleteMapping("/florist/{id}")
    public ResponseEntity<?> deleteFlorist(@PathVariable Long id) {
        try {
            boolean deleted = floristService.deleteFlorist(id);
            if (deleted) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Florist deleted successfully");
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "Florist not found with ID: " + id);
                return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Failed to delete florist: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Florist Application API is running");
        response.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}