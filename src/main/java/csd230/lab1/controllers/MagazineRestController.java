package csd230.lab1.controllers;

import csd230.lab1.controllers.exceptions.MagazineNotFoundException;
import csd230.lab1.entities.MagazineEntity;
import csd230.lab1.repositories.MagazineRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Magazine REST API", description = "JSON API for managing magazines")
@RestController
@RequestMapping("/api/rest/magazines")
@CrossOrigin(origins = "*")
public class MagazineRestController {

    private final MagazineRepository magazineRepository;

    public MagazineRestController(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }


    @Operation(summary = "Get all magazines as JSON")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
    @GetMapping
    public List<MagazineEntity> all() {
        return magazineRepository.findAll();
    }


    @Operation(summary = "Get a single magazine by ID")
    @ApiResponse(responseCode = "200", description = "Magazine found")
    @ApiResponse(responseCode = "404", description = "Magazine not found")
    @GetMapping("/{id}")
    public MagazineEntity getMagazine(@PathVariable Long id) {
        return magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }


    @Operation(summary = "Create a new magazine")
    @ApiResponse(responseCode = "200", description = "Magazine created successfully")
    @PostMapping
    public MagazineEntity newMagazine(@RequestBody MagazineEntity newMagazine) {
        System.out.println("Received: " + newMagazine);
        MagazineEntity saved = magazineRepository.save(newMagazine);
        System.out.println("Saved: " + saved);
        return saved;
    }



    @Operation(summary = "Update or replace a magazine")
    @ApiResponse(responseCode = "200", description = "Magazine updated successfully")
    @PutMapping("/{id}")
    public MagazineEntity replaceMagazine(@RequestBody MagazineEntity newMagazine,
                                          @PathVariable Long id) {

        return magazineRepository.findById(id)
                .map(magazine -> {
                    magazine.setTitle(newMagazine.getTitle());
                    magazine.setPrice(newMagazine.getPrice());
                    magazine.setCopies(newMagazine.getCopies());
                    magazine.setOrderQty(newMagazine.getOrderQty());
                    magazine.setCurrentIssue(newMagazine.getCurrentIssue());
                    return magazineRepository.save(magazine);
                })
                .orElseGet(() -> {
                    newMagazine.setId(id);
                    return magazineRepository.save(newMagazine);
                });
    }

    @Operation(summary = "Delete a magazine")
    @ApiResponse(responseCode = "200", description = "Magazine deleted successfully")
    @DeleteMapping("/{id}")
    public void deleteMagazine(@PathVariable Long id) {
        magazineRepository.deleteById(id);
    }
}
