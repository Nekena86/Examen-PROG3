package hei.school.td5springboot.service;



import hei.school.td5springboot.model.Dish;
import hei.school.td5springboot.model.Ingredient;
import hei.school.td5springboot.repository.DishRepository;

import java.util.List;

public class DishService {

    private final DishRepository repo = new DishRepository();

    public List<Dish> getAll() {
        return repo.findAll();
    }

    public List<Ingredient> getIngredientsByDish(
            Long id,
            String name,
            Double price) {

        if (!repo.existsDish(id)) {
            return null;
        }

        return repo.findIngredientsByDish(id, name, price);
    }
}
