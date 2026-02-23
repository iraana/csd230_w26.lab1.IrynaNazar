package csd230.lab1.controllers;

import csd230.lab1.controllers.exceptions.TicketNotFoundException;
import csd230.lab1.entities.TicketEntity;
import csd230.lab1.repositories.TicketRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Ticket REST API", description = "JSON API for managing tickets")
@RestController
@RequestMapping("/api/rest/tickets")
@CrossOrigin(origins = "*")
public class TicketRestController {

    private final TicketRepository ticketRepository;

    public TicketRestController(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }


    @Operation(summary = "Get all tickets")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved tickets")
    @GetMapping
    public List<TicketEntity> all() {
        return ticketRepository.findAll();
    }


    @Operation(summary = "Get a ticket by ID")
    @ApiResponse(responseCode = "200", description = "Ticket found")
    @ApiResponse(responseCode = "404", description = "Ticket not found")
    @GetMapping("/{id}")
    public TicketEntity getOne(@PathVariable Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }


    @Operation(summary = "Create a new ticket")
    @ApiResponse(responseCode = "200", description = "Ticket created successfully")
    @PostMapping
    public TicketEntity create(@RequestBody TicketEntity newTicket) {
        return ticketRepository.save(newTicket);
    }


    @Operation(summary = "Update or replace a ticket")
    @ApiResponse(responseCode = "200", description = "Ticket updated successfully")
    @PutMapping("/{id}")
    public TicketEntity replace(@RequestBody TicketEntity newTicket,
                                @PathVariable Long id) {

        return ticketRepository.findById(id)
                .map(existing -> {
                    existing.setDescription(newTicket.getDescription());
                    existing.setPrice(newTicket.getPrice());
                    return ticketRepository.save(existing);
                })
                .orElseGet(() -> {
                    newTicket.setId(id);
                    return ticketRepository.save(newTicket);
                });
    }


    @Operation(summary = "Delete a ticket")
    @ApiResponse(responseCode = "200", description = "Ticket deleted successfully")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ticketRepository.deleteById(id);
    }
}
