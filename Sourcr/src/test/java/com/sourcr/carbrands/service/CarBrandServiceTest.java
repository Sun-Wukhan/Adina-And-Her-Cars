package com.sourcr.carbrands.service;

import com.sourcr.carbrands.model.CarBrand;
import com.sourcr.carbrands.repository.CarBrandRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CarBrandService.
 * Tests business logic and error handling scenarios.
 */
@ExtendWith(MockitoExtension.class)
class CarBrandServiceTest {

    @Mock
    private CarBrandRepository carBrandRepository;

    @InjectMocks
    private CarBrandService carBrandService;

    private CarBrand testCarBrand;
    private List<CarBrand> testCarBrands;

    /**
     * Set up test data before each test.
     */
    @BeforeEach
    void setUp() {
        testCarBrand = new CarBrand("Toyota", "Japanese automotive manufacturer", "Japan", 1937);
        testCarBrand.setId(1L);
        
        CarBrand brand2 = new CarBrand("BMW", "German luxury automotive manufacturer", "Germany", 1916);
        brand2.setId(2L);
        
        testCarBrands = Arrays.asList(testCarBrand, brand2);
    }

    /**
     * Test getting all car brands.
     */
    @Test
    void testGetAllCarBrands() {
        // Given
        when(carBrandRepository.findAll()).thenReturn(testCarBrands);

        // When
        List<CarBrand> result = carBrandService.getAllCarBrands();

        // Then
        assertEquals(2, result.size());
        assertEquals("Toyota", result.get(0).getName());
        assertEquals("BMW", result.get(1).getName());
        verify(carBrandRepository).findAll();
    }

    /**
     * Test getting car brand by ID when it exists.
     */
    @Test
    void testGetCarBrandById_Found() {
        // Given
        when(carBrandRepository.findById(1L)).thenReturn(Optional.of(testCarBrand));

        // When
        Optional<CarBrand> result = carBrandService.getCarBrandById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Toyota", result.get().getName());
        verify(carBrandRepository).findById(1L);
    }

    /**
     * Test getting car brand by ID when it doesn't exist.
     */
    @Test
    void testGetCarBrandById_NotFound() {
        // Given
        when(carBrandRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<CarBrand> result = carBrandService.getCarBrandById(999L);

        // Then
        assertFalse(result.isPresent());
        verify(carBrandRepository).findById(999L);
    }

    /**
     * Test creating a new car brand successfully.
     */
    @Test
    void testCreateCarBrand_Success() {
        // Given
        CarBrand newCarBrand = new CarBrand("Honda");
        when(carBrandRepository.existsByNameIgnoreCase("Honda")).thenReturn(false);
        when(carBrandRepository.save(any(CarBrand.class))).thenReturn(newCarBrand);

        // When
        CarBrand result = carBrandService.createCarBrand(newCarBrand);

        // Then
        assertNotNull(result);
        assertEquals("Honda", result.getName());
        assertNotNull(result.getCreatedAt());
        assertNotNull(result.getUpdatedAt());
        verify(carBrandRepository).existsByNameIgnoreCase("Honda");
        verify(carBrandRepository).save(newCarBrand);
    }

    /**
     * Test creating a car brand with duplicate name.
     */
    @Test
    void testCreateCarBrand_DuplicateName() {
        // Given
        CarBrand duplicateCarBrand = new CarBrand("Toyota");
        when(carBrandRepository.existsByNameIgnoreCase("Toyota")).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.createCarBrand(duplicateCarBrand)
        );
        
        assertEquals("Car brand with name 'Toyota' already exists", exception.getMessage());
        verify(carBrandRepository).existsByNameIgnoreCase("Toyota");
        verify(carBrandRepository, never()).save(any());
    }

    /**
     * Test creating a car brand with null name.
     */
    @Test
    void testCreateCarBrand_NullName() {
        // Given
        CarBrand carBrandWithNullName = new CarBrand();
        carBrandWithNullName.setName(null);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.createCarBrand(carBrandWithNullName)
        );
        
        assertEquals("Car brand name cannot be null or empty", exception.getMessage());
        verify(carBrandRepository, never()).existsByNameIgnoreCase(any());
        verify(carBrandRepository, never()).save(any());
    }

    /**
     * Test creating a car brand with empty name.
     */
    @Test
    void testCreateCarBrand_EmptyName() {
        // Given
        CarBrand carBrandWithEmptyName = new CarBrand();
        carBrandWithEmptyName.setName("   ");

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.createCarBrand(carBrandWithEmptyName)
        );
        
        assertEquals("Car brand name cannot be null or empty", exception.getMessage());
        verify(carBrandRepository, never()).existsByNameIgnoreCase(any());
        verify(carBrandRepository, never()).save(any());
    }

    /**
     * Test updating an existing car brand successfully.
     */
    @Test
    void testUpdateCarBrand_Success() {
        // Given
        CarBrand updatedData = new CarBrand();
        updatedData.setName("Toyota Motors");
        updatedData.setDescription("Updated description");
        
        when(carBrandRepository.findById(1L)).thenReturn(Optional.of(testCarBrand));
        when(carBrandRepository.existsByNameIgnoreCase("Toyota Motors")).thenReturn(false);
        when(carBrandRepository.save(any(CarBrand.class))).thenReturn(testCarBrand);

        // When
        CarBrand result = carBrandService.updateCarBrand(1L, updatedData);

        // Then
        assertNotNull(result);
        verify(carBrandRepository).findById(1L);
        verify(carBrandRepository).existsByNameIgnoreCase("Toyota Motors");
        verify(carBrandRepository).save(testCarBrand);
    }

    /**
     * Test updating a non-existent car brand.
     */
    @Test
    void testUpdateCarBrand_NotFound() {
        // Given
        CarBrand updatedData = new CarBrand();
        updatedData.setName("Updated Name");
        when(carBrandRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.updateCarBrand(999L, updatedData)
        );
        
        assertEquals("Car brand with ID '999' not found", exception.getMessage());
        verify(carBrandRepository).findById(999L);
        verify(carBrandRepository, never()).save(any());
    }

    /**
     * Test updating car brand with duplicate name.
     */
    @Test
    void testUpdateCarBrand_DuplicateName() {
        // Given
        CarBrand updatedData = new CarBrand();
        updatedData.setName("BMW"); // This name already exists
        
        when(carBrandRepository.findById(1L)).thenReturn(Optional.of(testCarBrand));
        when(carBrandRepository.existsByNameIgnoreCase("BMW")).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.updateCarBrand(1L, updatedData)
        );
        
        assertEquals("Car brand with name 'BMW' already exists", exception.getMessage());
        verify(carBrandRepository).findById(1L);
        verify(carBrandRepository).existsByNameIgnoreCase("BMW");
        verify(carBrandRepository, never()).save(any());
    }

    /**
     * Test deleting an existing car brand.
     */
    @Test
    void testDeleteCarBrand_Success() {
        // Given
        when(carBrandRepository.existsById(1L)).thenReturn(true);

        // When
        carBrandService.deleteCarBrand(1L);

        // Then
        verify(carBrandRepository).existsById(1L);
        verify(carBrandRepository).deleteById(1L);
    }

    /**
     * Test deleting a non-existent car brand.
     */
    @Test
    void testDeleteCarBrand_NotFound() {
        // Given
        when(carBrandRepository.existsById(999L)).thenReturn(false);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> carBrandService.deleteCarBrand(999L)
        );
        
        assertEquals("Car brand with ID '999' not found", exception.getMessage());
        verify(carBrandRepository).existsById(999L);
        verify(carBrandRepository, never()).deleteById(any());
    }

    /**
     * Test searching car brands by name.
     */
    @Test
    void testSearchCarBrandsByName() {
        // Given
        when(carBrandRepository.findByNameContainingIgnoreCase("toy")).thenReturn(Arrays.asList(testCarBrand));

        // When
        List<CarBrand> result = carBrandService.searchCarBrandsByName("toy");

        // Then
        assertEquals(1, result.size());
        assertEquals("Toyota", result.get(0).getName());
        verify(carBrandRepository).findByNameContainingIgnoreCase("toy");
    }

    /**
     * Test getting car brands by country.
     */
    @Test
    void testGetCarBrandsByCountry() {
        // Given
        when(carBrandRepository.findByCountryIgnoreCase("Japan")).thenReturn(Arrays.asList(testCarBrand));

        // When
        List<CarBrand> result = carBrandService.getCarBrandsByCountry("Japan");

        // Then
        assertEquals(1, result.size());
        assertEquals("Toyota", result.get(0).getName());
        verify(carBrandRepository).findByCountryIgnoreCase("Japan");
    }

    /**
     * Test checking if car brand exists by ID.
     */
    @Test
    void testExistsById() {
        // Given
        when(carBrandRepository.existsById(1L)).thenReturn(true);
        when(carBrandRepository.existsById(999L)).thenReturn(false);

        // When & Then
        assertTrue(carBrandService.existsById(1L));
        assertFalse(carBrandService.existsById(999L));
        
        verify(carBrandRepository).existsById(1L);
        verify(carBrandRepository).existsById(999L);
    }

    /**
     * Test getting total count of car brands.
     */
    @Test
    void testGetTotalCount() {
        // Given
        when(carBrandRepository.count()).thenReturn(5L);

        // When
        long result = carBrandService.getTotalCount();

        // Then
        assertEquals(5L, result);
        verify(carBrandRepository).count();
    }
}

