package com.example.demo_pets.service;

import com.example.demo_pets.dto.PetRequest;
import com.example.demo_pets.dto.PetResponse;
import com.example.demo_pets.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for PetService.
 */
@SpringBootTest
class PetServiceTest {

    @Autowired
    private PetService petService;

    @Test
    void shouldCreatePet() {
        PetRequest request = new PetRequest("Buddy", "Dog", 3, "John Doe");

        PetResponse response = petService.createPet(request);

        assertNotNull(response);
        assertNotNull(response.getId());
        assertEquals("Buddy", response.getName());
        assertEquals("Dog", response.getSpecies());
        assertEquals(3, response.getAge());
        assertEquals("John Doe", response.getOwnerName());
    }

    @Test
    void shouldGetPetById() {
        // Create a pet first
        PetRequest request = new PetRequest("Whiskers", "Cat", 2, "Jane Smith");
        PetResponse createdPet = petService.createPet(request);

        // Get the pet by ID
        PetResponse retrievedPet = petService.getPetById(createdPet.getId());

        assertNotNull(retrievedPet);
        assertEquals(createdPet.getId(), retrievedPet.getId());
        assertEquals("Whiskers", retrievedPet.getName());
        assertEquals("Cat", retrievedPet.getSpecies());
        assertEquals(2, retrievedPet.getAge());
    }

    @Test
    void shouldGetAllPets() {
        // Create some pets
        petService.createPet(new PetRequest("Pet1", "Dog", 1, "Owner1"));
        petService.createPet(new PetRequest("Pet2", "Cat", 2, "Owner2"));

        List<PetResponse> allPets = petService.getAllPets();

        assertNotNull(allPets);
        assertTrue(allPets.size() >= 2);
    }

    @Test
    void shouldUpdatePet() {
        // Create a pet first
        PetRequest createRequest = new PetRequest("Fluffy", "Rabbit", 1, "Alice");
        PetResponse createdPet = petService.createPet(createRequest);

        // Update the pet
        PetRequest updateRequest = new PetRequest("Fluffy Updated", "Rabbit", 2, "Alice Updated");
        PetResponse updatedPet = petService.updatePet(createdPet.getId(), updateRequest);

        assertNotNull(updatedPet);
        assertEquals(createdPet.getId(), updatedPet.getId());
        assertEquals("Fluffy Updated", updatedPet.getName());
        assertEquals(2, updatedPet.getAge());
        assertEquals("Alice Updated", updatedPet.getOwnerName());
    }

    @Test
    void shouldDeletePet() {
        // Create a pet first
        PetRequest request = new PetRequest("Temporary", "Dog", 1, "Someone");
        PetResponse createdPet = petService.createPet(request);

        // Delete the pet
        petService.deletePet(createdPet.getId());

        // Verify pet is deleted
        assertThrows(ResourceNotFoundException.class, () -> {
            petService.getPetById(createdPet.getId());
        });
    }

    @Test
    void shouldThrowExceptionWhenPetNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> {
            petService.getPetById(99999L);
        });
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentPet() {
        PetRequest updateRequest = new PetRequest("Test", "Dog", 1, "Owner");

        assertThrows(ResourceNotFoundException.class, () -> {
            petService.updatePet(99999L, updateRequest);
        });
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentPet() {
        assertThrows(ResourceNotFoundException.class, () -> {
            petService.deletePet(99999L);
        });
    }

    @Test
    void shouldCreatePetWithOptionalFields() {
        PetRequest request = new PetRequest("MinimalPet", "Cat", null, null);

        PetResponse response = petService.createPet(request);

        assertNotNull(response);
        assertNotNull(response.getId());
        assertEquals("MinimalPet", response.getName());
        assertEquals("Cat", response.getSpecies());
        assertNull(response.getAge());
        assertNull(response.getOwnerName());
    }

    @Test
    void shouldHandleZeroAge() {
        PetRequest request = new PetRequest("YoungPet", "Dog", 0, "Owner");

        PetResponse response = petService.createPet(request);

        assertNotNull(response);
        assertEquals(0, response.getAge());
    }
}

