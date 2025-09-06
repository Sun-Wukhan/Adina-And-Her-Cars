package com.sourcr.carbrands.repository;

import com.sourcr.carbrands.model.CarBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for CarBrand entity.
 * Extends JpaRepository to provide CRUD operations and custom query methods.
 */
@Repository
public interface CarBrandRepository extends JpaRepository<CarBrand, Long> {

    /**
     * Find a car brand by name (case-insensitive).
     * 
     * @param name the name of the car brand
     * @return optional car brand if found
     */
    Optional<CarBrand> findByNameIgnoreCase(String name);

    /**
     * Find all car brands by country (case-insensitive).
     * 
     * @param country the country of origin
     * @return list of car brands from the specified country
     */
    List<CarBrand> findByCountryIgnoreCase(String country);

    /**
     * Find all car brands founded in a specific year.
     * 
     * @param year the founding year
     * @return list of car brands founded in the specified year
     */
    List<CarBrand> findByFoundedYear(Integer year);

    /**
     * Find all car brands founded between two years (inclusive).
     * 
     * @param startYear the start year (inclusive)
     * @param endYear the end year (inclusive)
     * @return list of car brands founded between the specified years
     */
    List<CarBrand> findByFoundedYearBetween(Integer startYear, Integer endYear);

    /**
     * Find all car brands where the name contains the specified string (case-insensitive).
     * 
     * @param name the partial name to search for
     * @return list of car brands containing the specified string in their name
     */
    List<CarBrand> findByNameContainingIgnoreCase(String name);

    /**
     * Check if a car brand with the given name exists (case-insensitive).
     * 
     * @param name the name to check
     * @return true if a car brand with the name exists, false otherwise
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Find all car brands ordered by name ascending.
     * 
     * @return list of all car brands ordered by name
     */
    @Query("SELECT c FROM CarBrand c ORDER BY c.name ASC")
    List<CarBrand> findAllOrderByNameAsc();

    /**
     * Find all car brands ordered by founded year descending (newest first).
     * 
     * @return list of all car brands ordered by founded year descending
     */
    List<CarBrand> findAllByOrderByFoundedYearDesc();

    /**
     * Count car brands by country.
     * 
     * @param country the country to count brands for
     * @return number of car brands from the specified country
     */
    long countByCountryIgnoreCase(String country);
}
