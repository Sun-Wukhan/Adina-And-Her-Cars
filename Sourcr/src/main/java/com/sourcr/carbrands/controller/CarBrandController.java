package com.sourcr.carbrands.controller;

import com.sourcr.carbrands.model.CarBrand;
import com.sourcr.carbrands.service.CarBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

/**
 * REST Controller for managing car brands.
 * Provides endpoints for CRUD operations on car brands.
 */
@RestController
@RequestMapping("/api/v1/car-brands")
@CrossOrigin(origins = "*") // Allow all origins for development - configure properly for production
public class CarBrandController {

    private final CarBrandService carBrandService;

    /**
     * Constructor for CarBrandController.
     * 
     * @param carBrandService the car brand service
     */
    @Autowired
    public CarBrandController(CarBrandService carBrandService) {
        this.carBrandService = carBrandService;
    }

    /**
     * Get all car brands.
     * 
     * @param orderBy optional parameter to order results (name, founded-year)
     * @return list of all car brands
     */
    @GetMapping
    public ResponseEntity<List<CarBrand>> getAllCarBrands(
            @RequestParam(value = "orderBy", required = false) String orderBy) {
        
        try {
            List<CarBrand> carBrands;
            
            if ("name".equalsIgnoreCase(orderBy)) {
                carBrands = carBrandService.getAllCarBrandsOrderedByName();
            } else {
                carBrands = carBrandService.getAllCarBrands();
            }
            
            return ResponseEntity.ok(carBrands);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get a car brand by ID.
     * 
     * @param id the ID of the car brand
     * @return the car brand if found, 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<CarBrand> getCarBrandById(@PathVariable Long id) {
        try {
            Optional<CarBrand> carBrand = carBrandService.getCarBrandById(id);
            
            if (carBrand.isPresent()) {
                return ResponseEntity.ok(carBrand.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Search car brands by name.
     * 
     * @param name the name to search for
     * @return list of car brands matching the search criteria
     */
    @GetMapping("/search")
    public ResponseEntity<List<CarBrand>> searchCarBrandsByName(
            @RequestParam(value = "name") String name) {
        
        try {
            List<CarBrand> carBrands = carBrandService.searchCarBrandsByName(name);
            return ResponseEntity.ok(carBrands);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get car brands by country.
     * 
     * @param country the country to filter by
     * @return list of car brands from the specified country
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<CarBrand>> getCarBrandsByCountry(@PathVariable String country) {
        try {
            List<CarBrand> carBrands = carBrandService.getCarBrandsByCountry(country);
            return ResponseEntity.ok(carBrands);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get car brands by founded year.
     * 
     * @param year the founding year to filter by
     * @return list of car brands founded in the specified year
     */
    @GetMapping("/founded-year/{year}")
    public ResponseEntity<List<CarBrand>> getCarBrandsByFoundedYear(@PathVariable Integer year) {
        try {
            List<CarBrand> carBrands = carBrandService.getCarBrandsByFoundedYear(year);
            return ResponseEntity.ok(carBrands);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Create a new car brand.
     * 
     * @param carBrand the car brand to create
     * @return the created car brand with 201 status, or error response
     */
    @PostMapping
    public ResponseEntity<?> createCarBrand(@Valid @RequestBody CarBrand carBrand) {
        try {
            CarBrand createdCarBrand = carBrandService.createCarBrand(carBrand);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCarBrand);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Internal server error occurred while creating car brand");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Update an existing car brand.
     * 
     * @param id the ID of the car brand to update
     * @param carBrand the updated car brand data
     * @return the updated car brand, or error response
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCarBrand(@PathVariable Long id, @Valid @RequestBody CarBrand carBrand) {
        try {
            CarBrand updatedCarBrand = carBrandService.updateCarBrand(id, carBrand);
            return ResponseEntity.ok(updatedCarBrand);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Internal server error occurred while updating car brand");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Delete a car brand by ID.
     * 
     * @param id the ID of the car brand to delete
     * @return 204 No Content if successful, or error response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCarBrand(@PathVariable Long id) {
        try {
            carBrandService.deleteCarBrand(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Internal server error occurred while deleting car brand");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Get statistics about car brands.
     * 
     * @return statistics including total count and other metrics
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getCarBrandStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalCount", carBrandService.getTotalCount());
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Check if a car brand exists by name.
     * 
     * @param name the name to check
     * @return response indicating whether the car brand exists
     */
    @GetMapping("/exists")
    public ResponseEntity<Map<String, Boolean>> checkCarBrandExists(
            @RequestParam(value = "name") String name) {
        
        try {
            boolean exists = carBrandService.existsByName(name);
            Map<String, Boolean> response = new HashMap<>();
            response.put("exists", exists);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Exception handler for validation errors.
     * 
     * @param e the exception
     * @return error response with validation details
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            org.springframework.web.bind.MethodArgumentNotValidException e) {
        
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
