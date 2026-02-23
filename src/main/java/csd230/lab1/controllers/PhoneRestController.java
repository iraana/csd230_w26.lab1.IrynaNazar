package csd230.lab1.controllers;

import csd230.lab1.entities.PhoneEntity;
import csd230.lab1.repositories.PhoneRepository;
import csd230.lab1.controllers.exceptions.PhoneNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Phone REST API", description = "JSON API for managing phones")
@RestController
@RequestMapping("/api/rest/phones")
@CrossOrigin(origins = "*")
public class PhoneRestController {

    private final PhoneRepository repository;

    public PhoneRestController(PhoneRepository repository) {
        this.repository = repository;
    }

    @Operation(summary = "Get all phones")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of phones")
    @GetMapping
    public List<PhoneEntity> getAllPhones() {
        return repository.findAll();
    }

    @Operation(summary = "Get a phone by ID")
    @ApiResponse(responseCode = "200", description = "Phone found")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @GetMapping("/{id}")
    public PhoneEntity getPhone(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PhoneNotFoundException(id));
    }

    @Operation(summary = "Create a new phone")
    @ApiResponse(responseCode = "200", description = "Phone successfully created")
    @PostMapping
    public PhoneEntity createPhone(@RequestBody PhoneEntity newPhone) {
        return repository.save(newPhone);
    }

    @Operation(summary = "Update or replace a phone")
    @ApiResponse(responseCode = "200", description = "Phone successfully updated")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @PutMapping("/{id}")
    public PhoneEntity replacePhone(@RequestBody PhoneEntity newPhone, @PathVariable Long id) {
        return repository.findById(id)
                .map(phone -> {
                    phone.setBrand(newPhone.getBrand());
                    phone.setPrice(newPhone.getPrice());
                    phone.setStorage(newPhone.getStorage());
                    return repository.save(phone);
                })
                .orElseThrow(() -> new PhoneNotFoundException(id));
    }

    @Operation(summary = "Delete a phone by ID")
    @ApiResponse(responseCode = "200", description = "Phone successfully deleted")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @DeleteMapping("/{id}")
    public void deletePhone(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new PhoneNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
