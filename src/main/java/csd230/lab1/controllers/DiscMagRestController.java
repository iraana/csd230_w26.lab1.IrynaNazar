package csd230.lab1.controllers;

import csd230.lab1.controllers.exceptions.DiscMagNotFoundException;
import csd230.lab1.entities.DiscMagEntity;
import csd230.lab1.repositories.DiscMagRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Disc Magazine REST API", description = "JSON API for managing disc magazines")
@RestController
@RequestMapping("/api/rest/discmagazines")
@CrossOrigin(origins = "*")
public class DiscMagRestController {

    private final DiscMagRepository discMagRepository;

    public DiscMagRestController(DiscMagRepository discMagRepository) {
        this.discMagRepository = discMagRepository;
    }


    @Operation(summary = "Get all disc magazines")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved disc magazines")
    @GetMapping
    public List<DiscMagEntity> all() {
        return discMagRepository.findAll();
    }


    @Operation(summary = "Get a disc magazine by ID")
    @ApiResponse(responseCode = "200", description = "Disc magazine found")
    @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    @GetMapping("/{id}")
    public DiscMagEntity getOne(@PathVariable Long id) {
        return discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
    }


    @Operation(summary = "Create a new disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine created successfully")
    @PostMapping
    public DiscMagEntity create(@RequestBody DiscMagEntity newDiscMag) {
        return discMagRepository.save(newDiscMag);
    }


    @Operation(summary = "Update or replace a disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine updated successfully")
    @PutMapping("/{id}")
    public DiscMagEntity replace(@RequestBody DiscMagEntity newDiscMag,
                                 @PathVariable Long id) {

        return discMagRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(newDiscMag.getTitle());
                    existing.setPrice(newDiscMag.getPrice());
                    existing.setCopies(newDiscMag.getCopies());
                    existing.setOrderQty(newDiscMag.getOrderQty());
                    existing.setCurrentIssue(newDiscMag.getCurrentIssue());
                    existing.setHasDisc(newDiscMag.isHasDisc());
                    return discMagRepository.save(existing);
                })
                .orElseGet(() -> {
                    newDiscMag.setId(id);
                    return discMagRepository.save(newDiscMag);
                });
    }


    @Operation(summary = "Delete a disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine deleted successfully")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        discMagRepository.deleteById(id);
    }
}
