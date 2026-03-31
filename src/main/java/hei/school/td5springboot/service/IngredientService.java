package hei.school.td5springboot.service;


import hei.school.td5springboot.model.Ingredient;
import hei.school.td5springboot.repository.IngredientRepository;

import java.util.List;

public class IngredientService {

    private final IngredientRepository repo = new IngredientRepository();

    public List<Ingredient> getAll() {
        return repo.findAll();
    }

    public Ingredient getById(Long id) {
        return repo.findById(id);
    }
}
