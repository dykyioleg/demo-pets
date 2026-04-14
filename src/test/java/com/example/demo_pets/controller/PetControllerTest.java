package com.example.demo_pets.controller;

import com.example.demo_pets.dto.PetRequest;
import com.example.demo_pets.dto.PetResponse;
import com.example.demo_pets.exception.ResourceNotFoundException;
import com.example.demo_pets.service.PetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit tests for PetController using Mockito.
 * Tests the controller layer in isolation by mocking the service layer.
 */
@ExtendWith(MockitoExtension.class)
class PetControllerTest {

    @Mock
    private PetService petService;

    @InjectMocks
    private PetController petController;

    private PetRequest validPetRequest;
    private PetResponse petResponse;

    @BeforeEach
    void setUp() {
        // Setup test data
        validPetRequest = new PetRequest("Buddy", "Dog", 3, "John Doe");
        petResponse = new PetResponse(1L, "Buddy", "Dog", 3, "John Doe");
    }


    @Test
    void shouldCreatePet_WhenValidRequest() {
        // Given
        when(petService.createPet(any(PetRequest.class))).thenReturn(petResponse);

        // When
        ResponseEntity<PetResponse> response = petController.createPet(validPetRequest);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Buddy", response.getBody().getName());
        assertEquals("Dog", response.getBody().getSpecies());
        assertEquals(3, response.getBody().getAge());
        assertEquals("John Doe", response.getBody().getOwnerName());

        verify(petService, times(1)).createPet(any(PetRequest.class));
    }

    @Test
    void shouldCreatePet_WhenOptionalFieldsAreNull() {
        // Given
        PetRequest requestWithNulls = new PetRequest("MinimalPet", "Cat", null, null);
        PetResponse responseWithNulls = new PetResponse(2L, "MinimalPet", "Cat", null, null);
        when(petService.createPet(any(PetRequest.class))).thenReturn(responseWithNulls);

        // When
        ResponseEntity<PetResponse> response = petController.createPet(requestWithNulls);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("MinimalPet", response.getBody().getName());
        assertNull(response.getBody().getAge());
        assertNull(response.getBody().getOwnerName());

        verify(petService, times(1)).createPet(any(PetRequest.class));
    }

    @Test
    void shouldCreatePet_WithZeroAge() {
        // Given
        PetRequest requestWithZeroAge = new PetRequest("NewPet", "Dog", 0, "Owner");
        PetResponse responseWithZeroAge = new PetResponse(3L, "NewPet", "Dog", 0, "Owner");
        when(petService.createPet(any(PetRequest.class))).thenReturn(responseWithZeroAge);

        // When
        ResponseEntity<PetResponse> response = petController.createPet(requestWithZeroAge);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(0, response.getBody().getAge());

        verify(petService, times(1)).createPet(any(PetRequest.class));
    }

    @Test
    void shouldGetPetById_WhenPetExists() {
        // Given
        when(petService.getPetById(1L)).thenReturn(petResponse);

        // When
        ResponseEntity<PetResponse> response = petController.getPetById(1L);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Buddy", response.getBody().getName());

        verify(petService, times(1)).getPetById(1L);
    }

    @Test
    void shouldThrowException_WhenPetDoesNotExist() {
        // Given
        when(petService.getPetById(99L))
                .thenThrow(new ResourceNotFoundException("Pet", 99L));

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> {
            petController.getPetById(99L);
        });

        verify(petService, times(1)).getPetById(99L);
    }

    @Test
    void shouldGetAllPets_WhenPetsExist() {
        // Given
        PetResponse pet1 = new PetResponse(1L, "Buddy", "Dog", 3, "John");
        PetResponse pet2 = new PetResponse(2L, "Whiskers", "Cat", 2, "Jane");
        List<PetResponse> pets = Arrays.asList(pet1, pet2);

        when(petService.getAllPets()).thenReturn(pets);

        // When
        ResponseEntity<List<PetResponse>> response = petController.getAllPets();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Buddy", response.getBody().get(0).getName());
        assertEquals("Whiskers", response.getBody().get(1).getName());

        verify(petService, times(1)).getAllPets();
    }

    @Test
    void shouldGetAllPets_WhenNoPetsExist() {
        // Given
        when(petService.getAllPets()).thenReturn(Collections.emptyList());

        // When
        ResponseEntity<List<PetResponse>> response = petController.getAllPets();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(petService, times(1)).getAllPets();
    }

    @Test
    void shouldUpdatePet_WhenValidRequest() {
        // Given
        PetRequest updateRequest = new PetRequest("Buddy Updated", "Dog", 4, "John Smith");
        PetResponse updatedResponse = new PetResponse(1L, "Buddy Updated", "Dog", 4, "John Smith");

        when(petService.updatePet(eq(1L), any(PetRequest.class))).thenReturn(updatedResponse);

        // When
        ResponseEntity<PetResponse> response = petController.updatePet(1L, updateRequest);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Buddy Updated", response.getBody().getName());
        assertEquals(4, response.getBody().getAge());
        assertEquals("John Smith", response.getBody().getOwnerName());

        verify(petService, times(1)).updatePet(eq(1L), any(PetRequest.class));
    }

    @Test
    void shouldThrowException_WhenUpdatingNonExistentPet() {
        // Given
        PetRequest updateRequest = new PetRequest("Test", "Dog", 1, "Owner");
        when(petService.updatePet(eq(99L), any(PetRequest.class)))
                .thenThrow(new ResourceNotFoundException("Pet", 99L));

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> {
            petController.updatePet(99L, updateRequest);
        });

        verify(petService, times(1)).updatePet(eq(99L), any(PetRequest.class));
    }

    @Test
    void shouldUpdatePet_WithNullOptionalFields() {
        // Given
        PetRequest updateRequest = new PetRequest("UpdatedName", "Cat", null, null);
        PetResponse updatedResponse = new PetResponse(1L, "UpdatedName", "Cat", null, null);

        when(petService.updatePet(eq(1L), any(PetRequest.class))).thenReturn(updatedResponse);

        // When
        ResponseEntity<PetResponse> response = petController.updatePet(1L, updateRequest);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(response.getBody().getAge());
        assertNull(response.getBody().getOwnerName());

        verify(petService, times(1)).updatePet(eq(1L), any(PetRequest.class));
    }


    @Test
    void shouldDeletePet_WhenPetExists() {
        // Given
        doNothing().when(petService).deletePet(1L);

        // When
        ResponseEntity<Void> response = petController.deletePet(1L);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(petService, times(1)).deletePet(1L);
    }

    @Test
    void shouldThrowException_WhenDeletingNonExistentPet() {
        // Given
        doThrow(new ResourceNotFoundException("Pet", 99L))
                .when(petService).deletePet(99L);

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> {
            petController.deletePet(99L);
        });

        verify(petService, times(1)).deletePet(99L);
    }

    @Test
    void shouldNotCallService_WhenNoMethodCalled() {
        // Verify that service methods are not called unless controller method is invoked
        verifyNoInteractions(petService);
    }

    @Test
    void shouldCallServiceExactlyOnce_ForEachControllerCall() {
        // Given
        when(petService.createPet(any(PetRequest.class))).thenReturn(petResponse);

        // When
        petController.createPet(validPetRequest);
        petController.createPet(validPetRequest);

        // Then
        verify(petService, times(2)).createPet(any(PetRequest.class));
    }

    @Test
    void shouldPassCorrectArguments_ToService() {
        // Given
        PetRequest specificRequest = new PetRequest("SpecificPet", "Bird", 1, "Owner");
        when(petService.createPet(specificRequest)).thenReturn(petResponse);

        // When
        petController.createPet(specificRequest);

        // Then
        verify(petService).createPet(specificRequest);
    }
}







