package com.sourcr.carbrands.service;

import com.sourcr.carbrands.model.CarBrand;
import com.sourcr.carbrands.repository.CarBrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing car brands.
 * Contains business logic and acts as an intermediary between controller and repository layers.
 */
@Service
public class CarBrandService {

    private final CarBrandRepository carBrandRepository;

    /**
     * Constructor for CarBrandService.
     * 
     * @param carBrandRepository the car brand repository
     */
    @Autowired
    public CarBrandService(CarBrandRepository carBrandRepository) {
        this.carBrandRepository = carBrandRepository;
    }

    /**
     * Retrieves all car brands.
     * 
     * @return list of all car brands
     */
    public List<CarBrand> getAllCarBrands() {
        return carBrandRepository.findAll();
    }

    /**
     * Retrieves all car brands ordered by name.
     * 
     * @return list of all car brands ordered by name
     */
    public List<CarBrand> getAllCarBrandsOrderedByName() {
        return carBrandRepository.findAllOrderByNameAsc();
    }

    /**
     * Retrieves a car brand by its ID.
     * 
     * @param id the ID of the car brand
     * @return optional car brand if found
     */
    public Optional<CarBrand> getCarBrandById(Long id) {
        return carBrandRepository.findById(id);
    }

    /**
     * Retrieves a car brand by its name (case-insensitive).
     * 
     * @param name the name of the car brand
     * @return optional car brand if found
     */
    public Optional<CarBrand> getCarBrandByName(String name) {
        return carBrandRepository.findByNameIgnoreCase(name);
    }

    /**
     * Retrieves all car brands from a specific country.
     * 
     * @param country the country of origin
     * @return list of car brands from the specified country
     */
    public List<CarBrand> getCarBrandsByCountry(String country) {
        return carBrandRepository.findByCountryIgnoreCase(country);
    }

    /**
     * Retrieves all car brands founded in a specific year.
     * 
     * @param year the founding year
     * @return list of car brands founded in the specified year
     */
    public List<CarBrand> getCarBrandsByFoundedYear(Integer year) {
        return carBrandRepository.findByFoundedYear(year);
    }

    /**
     * Searches for car brands by name containing the specified string.
     * 
     * @param name the partial name to search for
     * @return list of car brands containing the specified string in their name
     */
    public List<CarBrand> searchCarBrandsByName(String name) {
        return carBrandRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Creates a new car brand.
     * 
     * @param carBrand the car brand to create
     * @return the created car brand
     * @throws IllegalArgumentException if a car brand with the same name already exists
     */
    public CarBrand createCarBrand(CarBrand carBrand) {
        if (carBrand.getName() == null || carBrand.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Car brand name cannot be null or empty");
        }

        // Check if a car brand with the same name already exists
        if (carBrandRepository.existsByNameIgnoreCase(carBrand.getName())) {
            throw new IllegalArgumentException("Car brand with name '" + carBrand.getName() + "' already exists");
        }

        return carBrandRepository.save(carBrand);
    }

    /**
     * Updates an existing car brand.
     * 
     * @param id the ID of the car brand to update
     * @param updatedCarBrand the updated car brand data
     * @return the updated car brand
     * @throws IllegalArgumentException if the car brand is not found or name conflicts exist
     */
    public CarBrand updateCarBrand(Long id, CarBrand updatedCarBrand) {
        Optional<CarBrand> existingCarBrandOpt = carBrandRepository.findById(id);
        
        if (existingCarBrandOpt.isEmpty()) {
            throw new IllegalArgumentException("Car brand with ID '" + id + "' not found");
        }

        CarBrand existingCarBrand = existingCarBrandOpt.get();

        // Check if the new name conflicts with another car brand (excluding the current one)
        if (updatedCarBrand.getName() != null && 
            !updatedCarBrand.getName().equalsIgnoreCase(existingCarBrand.getName())) {
            
            if (carBrandRepository.existsByNameIgnoreCase(updatedCarBrand.getName())) {
                throw new IllegalArgumentException("Car brand with name '" + updatedCarBrand.getName() + "' already exists");
            }
        }

        // Update fields if provided
        if (updatedCarBrand.getName() != null && !updatedCarBrand.getName().trim().isEmpty()) {
            existingCarBrand.setName(updatedCarBrand.getName().trim());
        }
        
        if (updatedCarBrand.getDescription() != null) {
            existingCarBrand.setDescription(updatedCarBrand.getDescription());
        }
        
        if (updatedCarBrand.getCountry() != null) {
            existingCarBrand.setCountry(updatedCarBrand.getCountry());
        }
        
        if (updatedCarBrand.getFoundedYear() != null) {
            existingCarBrand.setFoundedYear(updatedCarBrand.getFoundedYear());
        }

        return carBrandRepository.save(existingCarBrand);
    }

    /**
     * Deletes a car brand by its ID.
     * 
     * @param id the ID of the car brand to delete
     * @throws IllegalArgumentException if the car brand is not found
     */
    public void deleteCarBrand(Long id) {
        if (!carBrandRepository.existsById(id)) {
            throw new IllegalArgumentException("Car brand with ID '" + id + "' not found");
        }
        
        carBrandRepository.deleteById(id);
    }

    /**
     * Checks if a car brand exists by ID.
     * 
     * @param id the ID to check
     * @return true if the car brand exists, false otherwise
     */
    public boolean existsById(Long id) {
        return carBrandRepository.existsById(id);
    }

    /**
     * Checks if a car brand exists by name.
     * 
     * @param name the name to check
     * @return true if the car brand exists, false otherwise
     */
    public boolean existsByName(String name) {
        return carBrandRepository.existsByNameIgnoreCase(name);
    }

    /**
     * Gets the total count of car brands.
     * 
     * @return the total number of car brands
     */
    public long getTotalCount() {
        return carBrandRepository.count();
    }

    /**
     * Gets the count of car brands by country.
     * 
     * @param country the country to count brands for
     * @return the number of car brands from the specified country
     */
    public long getCountByCountry(String country) {
        return carBrandRepository.countByCountryIgnoreCase(country);
    }
}
