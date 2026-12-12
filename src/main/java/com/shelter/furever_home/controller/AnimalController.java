package com.shelter.furever_home.controller;


import com.shelter.furever_home.repository.AnimalRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnimalController {

    private final AnimalRepository animalRepository;

    public AnimalController(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @GetMapping("/animals")
    public String showAnimals(Model model) {
        model.addAttribute("animals", animalRepository.findAll());
        return "animals";
    }

}
