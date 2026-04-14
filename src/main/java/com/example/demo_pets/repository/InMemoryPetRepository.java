package com.example.demo_pets.repository;

import com.example.demo_pets.entity.Pet;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory implementation of PetRepository.
 * This mocks database access as required for the exercise.
 * Thread-safe implementation using ConcurrentHashMap.
 */
@Repository
public class InMemoryPetRepository implements PetRepository {

    private final Map<Long, Pet> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) {
            // Create new pet with auto-generated ID
            pet.setId(idGenerator.getAndIncrement());
        }
        // Clone the pet to avoid external modifications
        Pet savedPet = clonePet(pet);
        storage.put(savedPet.getId(), savedPet);
        return clonePet(savedPet);
    }

    @Override
    public Optional<Pet> findById(Long id) {
        Pet pet = storage.get(id);
        return Optional.ofNullable(pet).map(this::clonePet);
    }

    @Override
    public List<Pet> findAll() {
        return storage.values().stream()
                .map(this::clonePet)
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    /**
     * Clone a pet to ensure data isolation.
     */
    private Pet clonePet(Pet pet) {
        return new Pet(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getAge(),
                pet.getOwnerName()
        );
    }
}

