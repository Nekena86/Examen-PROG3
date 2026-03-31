package hei.school.td5springboot.controller;

import hei.school.td5springboot.model.Dish;
import hei.school.td5springboot.model.Ingredient;
import hei.school.td5springboot.service.DishService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dishes")
public class DishController {

    private final DishService service = new DishService();

    @GetMapping
    public List<Dish> getAll() {
        return service.getAll();
    }

    @GetMapping("/dishes/{id}/ingredients")
    public ResponseEntity<?> getDishIngredients(
            @PathVariable Long id,
            @RequestParam(required = false) String ingredientName,
            @RequestParam(required = false) Double ingredientPriceAround) {

        List<Ingredient> result =
                service.getIngredientsByDish(id, ingredientName, ingredientPriceAround);

        if (result == null) {
            return ResponseEntity.status(404)
                    .body("Dish.id=" + id + " is not found");
        }

        return ResponseEntity.ok(result);
    }
}
