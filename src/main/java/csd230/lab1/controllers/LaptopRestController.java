package csd230.lab1.controllers;

import csd230.lab1.controllers.exceptions.LaptopNotFoundException;
import csd230.lab1.entities.LaptopEntity;
import csd230.lab1.repositories.LaptopRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Laptop REST API", description = "JSON API for managing laptops")
@RestController
@RequestMapping("/api/rest/laptops")
@CrossOrigin(origins = "*")
public class LaptopRestController {

    private final LaptopRepository laptopRepository;

    public LaptopRestController(LaptopRepository laptopRepository) {
        this.laptopRepository = laptopRepository;
    }

    @Operation(summary = "Get all laptops as JSON")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of laptops")
    @GetMapping
    public List<LaptopEntity> all() {
        return laptopRepository.findAll();
    }

    @Operation(summary = "Get a single laptop by ID")
    @ApiResponse(responseCode = "200", description = "Laptop found")
    @ApiResponse(responseCode = "404", description = "Laptop not found")
    @GetMapping("/{id}")
    public LaptopEntity getLaptop(@PathVariable Long id) {
        return laptopRepository.findById(id)
                .orElseThrow(() -> new LaptopNotFoundException(id));
    }

    @Operation(summary = "Create a new laptop")
    @ApiResponse(responseCode = "200", description = "Laptop created successfully")
    @PostMapping
    public LaptopEntity newLaptop(@RequestBody LaptopEntity newLaptop) {
        return laptopRepository.save(newLaptop);
    }

    @Operation(summary = "Update or Replace a laptop")
    @ApiResponse(responseCode = "200", description = "Laptop updated successfully")
    @PutMapping("/{id}")
    public LaptopEntity replaceLaptop(@RequestBody LaptopEntity newLaptop,
                                      @PathVariable Long id) {

        return laptopRepository.findById(id)
                .map(laptop -> {
                    // Update fields specific to Laptop
                    laptop.setRamSize(newLaptop.getRamSize());

                    // Update fields inherited from ElectronicDeviceEntity
                    laptop.setBrand(newLaptop.getBrand());
                    laptop.setPrice(newLaptop.getPrice());

                    return laptopRepository.save(laptop);
                })
                .orElseGet(() -> {
                    newLaptop.setId(id);
                    return laptopRepository.save(newLaptop);
                });
    }

    @Operation(summary = "Delete a laptop")
    @ApiResponse(responseCode = "200", description = "Laptop deleted successfully")
    @DeleteMapping("/{id}")
    public void deleteLaptop(@PathVariable Long id) {
        laptopRepository.deleteById(id);
    }
}