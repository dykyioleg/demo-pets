package com.example.demo_pets.repository;

import com.example.demo_pets.entity.Pet;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Pet entity.
 * This abstraction allows for easy switching between different database implementations
 * (e.g., relational to non-relational databases).
 */
public interface PetRepository {

    /**
     * Save a pet to the repository.
     * @param pet the pet to save
     * @return the saved pet with generated ID
     */
    Pet save(Pet pet);

    /**
     * Find a pet by its ID.
     * @param id the pet ID
     * @return an Optional containing the pet if found, or empty otherwise
     */
    Optional<Pet> findById(Long id);

    /**
     * Find all pets in the repository.
     * @return a list of all pets
     */
    List<Pet> findAll();

    /**
     * Delete a pet by its ID.
     * @param id the pet ID
     * @return true if the pet was deleted, false otherwise
     */
    boolean deleteById(Long id);

    /**
     * Check if a pet exists by its ID.
     * @param id the pet ID
     * @return true if the pet exists, false otherwise
     */
    boolean existsById(Long id);
}

