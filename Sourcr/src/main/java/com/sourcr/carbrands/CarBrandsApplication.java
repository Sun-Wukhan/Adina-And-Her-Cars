package com.sourcr.carbrands;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Car Brands API.
 * This class bootstraps the Spring Boot application.
 */
@SpringBootApplication
public class CarBrandsApplication {

    /**
     * Main method to start the Spring Boot application.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(CarBrandsApplication.class, args);
        
        System.out.println("\n" +
                "=================================================================\n" +
                "    Car Brands API is now running!\n" +
                "    \n" +
                "    🚗 API Base URL: http://localhost:8080/api/v1/car-brands\n" +
                "    📖 Available endpoints:\n" +
                "       GET    /api/v1/car-brands           - Get all car brands\n" +
                "       GET    /api/v1/car-brands/{id}      - Get car brand by ID\n" +
                "       POST   /api/v1/car-brands           - Create new car brand\n" +
                "       PUT    /api/v1/car-brands/{id}      - Update car brand\n" +
                "       DELETE /api/v1/car-brands/{id}      - Delete car brand\n" +
                "       GET    /api/v1/car-brands/search?name=... - Search by name\n" +
                "       GET    /api/v1/car-brands/stats     - Get statistics\n" +
                "    \n" +
                "    💾 Database: SQLite (car_brands.db)\n" +
                "    🔧 Environment: " + System.getProperty("spring.profiles.active", "dev") + "\n" +
                "=================================================================\n");
    }
}
