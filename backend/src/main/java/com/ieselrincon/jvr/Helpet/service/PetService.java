package com.ieselrincon.jvr.Helpet.service;

import com.ieselrincon.jvr.Helpet.dto.PetDto;
import com.ieselrincon.jvr.Helpet.entities.Pet;
import com.ieselrincon.jvr.Helpet.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Pet createPet(PetDto.PetPayload payload) {
        Pet pet = new Pet();
        pet.setId(null);
        return setPetParams(payload, pet);
    }
    public Pet getPetById(long id) {
        return petRepository.findById(Math.toIntExact(id)).orElseThrow(() -> new RuntimeException("Pet not found"));

    }

    public Pet updatePet(long id, PetDto.PetPayload payload) {
        Pet pet = petRepository.findById(Math.toIntExact(id)).orElseThrow(() -> new RuntimeException("Pet not found"));
        return setPetParams(payload, pet);
    }

    public void deletePet(long id) {
        petRepository.deleteById(Math.toIntExact(id));
    }
    private Pet setPetParams(PetDto.PetPayload payload, Pet pet) {
        pet.setName(payload.name());
        pet.setSpecies(payload.species());
        pet.setBreed(payload.breed());
        pet.setAge(payload.age());
        return petRepository.save(pet);
    }
}
