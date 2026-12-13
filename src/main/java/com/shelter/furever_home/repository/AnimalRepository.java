package com.shelter.furever_home.repository;

import com.shelter.furever_home.entity.Animal;
import com.shelter.furever_home.entity.Species;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {

    List<Animal> findBySpecies(Species species);


    List<Animal> id(Integer id);
}
