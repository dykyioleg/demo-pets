package com.example.demo_pets.controller;

import com.example.demo_pets.dto.PetRequest;
import com.example.demo_pets.dto.PetResponse;
import com.example.demo_pets.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Pet management.
 * Provides endpoints for CRUD operations on pets.
 */
@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    /**
     * Create a new pet.
     * POST /api/pets
     * @param request the pet creation request
     * @return the created pet with 201 status
     */
    @PostMapping
    public ResponseEntity<PetResponse> createPet(@Valid @RequestBody PetRequest request) {
        PetResponse response = petService.createPet(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get a pet by ID.
     * GET /api/pets/{id}
     * @param id the pet ID
     * @return the pet response with 200 status
     */
    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> getPetById(@PathVariable Long id) {
        PetResponse response = petService.getPetById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Get all pets.
     * GET /api/pets
     * @return list of all pets with 200 status
     */
    @GetMapping
    public ResponseEntity<List<PetResponse>> getAllPets() {
        List<PetResponse> responses = petService.getAllPets();
        return ResponseEntity.ok(responses);
    }

    /**
     * Update an existing pet.
     * PUT /api/pets/{id}
     * @param id the pet ID
     * @param request the pet update request
     * @return the updated pet with 200 status
     */
    @PutMapping("/{id}")
    public ResponseEntity<PetResponse> updatePet(
            @PathVariable Long id,
            @Valid @RequestBody PetRequest request) {
        PetResponse response = petService.updatePet(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a pet by ID.
     * DELETE /api/pets/{id}
     * @param id the pet ID
     * @return 204 No Content status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }
}

