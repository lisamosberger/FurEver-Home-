package com.shelter.furever_home.controller;


import com.shelter.furever_home.entity.Animal;
import com.shelter.furever_home.entity.Species;
import com.shelter.furever_home.repository.AnimalRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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

    @GetMapping("/animals/new")
    public String showAddForm(Model model) {
        model.addAttribute("animal", new Animal());
        model.addAttribute("speciesList", Species.values());
        return "animal-form";
    }

    @PostMapping("/animals")
    public String saveAnimal(@Valid @ModelAttribute("animal") Animal animal,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            return "animal-form";
        }
        animalRepository.save(animal);
        return "redirect:/animals";
    }

    @PostMapping("/animals/{id}/delete")
    public String deleteAnimal(@PathVariable Long id) {
        animalRepository.deleteById(id);
        return "redirect:/animals";
    }
    @ModelAttribute("speciesList")
    public Species[] speciesList() {
        return Species.values();
    }

}
