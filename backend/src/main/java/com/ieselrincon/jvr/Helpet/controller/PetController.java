package com.ieselrincon.jvr.Helpet.controller;

import com.ieselrincon.jvr.Helpet.dto.PetDto;
import com.ieselrincon.jvr.Helpet.entities.Pet;
import com.ieselrincon.jvr.Helpet.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    public ResponseEntity<List<Pet>> getAllPets() {
        return ResponseEntity.ok(petService.getAllPets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable long id) {
        return ResponseEntity.ok(petService.getPetById(id));
    }

    @PostMapping
    public ResponseEntity<Pet> createPet(@Valid @RequestBody PetDto.PetPayload payload) {
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.createPet(payload));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pet> updatePet(@PathVariable long id, @Valid @RequestBody PetDto.PetPayload payload) {
        return ResponseEntity.ok(petService.updatePet(id, payload));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable long id) {
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }
}
