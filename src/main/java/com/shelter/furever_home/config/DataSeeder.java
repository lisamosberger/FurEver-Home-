package com.shelter.furever_home.config;

import com.shelter.furever_home.entity.Animal;
import com.shelter.furever_home.entity.Species;
import com.shelter.furever_home.repository.AnimalRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AnimalRepository animalRepository;

    public DataSeeder(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @Override
    public void run(String... args) {
        if (animalRepository.count() > 0) {
            return;
        }

        Animal Luna = new Animal();
        Luna.setName("Luna");
        Luna.setAge(2);
        Luna.setChipped(true);
        Luna.setColor("Striped");
        Luna.setDescription("A Tiger cat, loves to cuddle and has no known problems");
        Luna.setNeutered(true);
        Luna.setSpecies(Species.CAT);
        Luna.setPrice(new BigDecimal("250.00"));
        animalRepository.save(Luna);


    }
}