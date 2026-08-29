package praktikum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class DatabaseTest {

    @Test
    void availableBunsShouldReturnAllBuns() {
        Database database = new Database();

        List<Bun> buns = database.availableBuns();

        assertFalse(buns.isEmpty());
        assertEquals(3, buns.size());
        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100.0f, buns.get(0).getPrice());
    }

    @Test
    void availableIngredientsShouldReturnAllIngredients() {
        Database database = new Database();

        List<Ingredient> ingredients = database.availableIngredients();

        assertFalse(ingredients.isEmpty());
        assertEquals(6, ingredients.size());
        assertEquals("hot sauce", ingredients.get(0).getName());
        assertEquals(IngredientType.SAUCE, ingredients.get(0).getType());
    }
}