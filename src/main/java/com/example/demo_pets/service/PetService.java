package com.example.demo_pets.service;

import com.example.demo_pets.dto.PetRequest;
import com.example.demo_pets.dto.PetResponse;
import com.example.demo_pets.entity.Pet;
import com.example.demo_pets.exception.ResourceNotFoundException;
import com.example.demo_pets.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for managing pets.
 * Contains business logic and coordinates between controller and repository.
 */
@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    /**
     * Create a new pet.
     * @param request the pet creation request
     * @return the created pet response
     */
    public PetResponse createPet(PetRequest request) {
        Pet pet = mapToEntity(request);
        Pet savedPet = petRepository.save(pet);
        return mapToResponse(savedPet);
    }

    /**
     * Get a pet by ID.
     * @param id the pet ID
     * @return the pet response
     * @throws ResourceNotFoundException if pet not found
     */
    public PetResponse getPetById(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet", id));
        return mapToResponse(pet);
    }

    /**
     * Get all pets.
     * @return list of all pet responses
     */
    public List<PetResponse> getAllPets() {
        return petRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Update an existing pet.
     * @param id the pet ID
     * @param request the pet update request
     * @return the updated pet response
     * @throws ResourceNotFoundException if pet not found
     */
    public PetResponse updatePet(Long id, PetRequest request) {
        if (!petRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pet", id);
        }

        Pet pet = mapToEntity(request);
        pet.setId(id);
        Pet updatedPet = petRepository.save(pet);
        return mapToResponse(updatedPet);
    }

    /**
     * Delete a pet by ID.
     * @param id the pet ID
     * @throws ResourceNotFoundException if pet not found
     */
    public void deletePet(Long id) {
        if (!petRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pet", id);
        }
        petRepository.deleteById(id);
    }

    /**
     * Map PetRequest to Pet entity.
     */
    private Pet mapToEntity(PetRequest request) {
        Pet pet = new Pet();
        pet.setName(request.getName());
        pet.setSpecies(request.getSpecies());
        pet.setAge(request.getAge());
        pet.setOwnerName(request.getOwnerName());
        return pet;
    }

    /**
     * Map Pet entity to PetResponse.
     */
    private PetResponse mapToResponse(Pet pet) {
        return new PetResponse(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getAge(),
                pet.getOwnerName()
        );
    }
}

