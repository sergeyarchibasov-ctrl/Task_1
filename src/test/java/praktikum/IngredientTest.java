package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @Test
    void getPriceShouldReturnCorrectPrice() {
        Ingredient ingredient = new Ingredient(
                IngredientType.SAUCE,
                "hot sauce",
                100.0f
        );

        assertEquals(100.0f, ingredient.getPrice());
    }

    @Test
    void getNameShouldReturnCorrectName() {
        Ingredient ingredient = new Ingredient(
                IngredientType.SAUCE,
                "hot sauce",
                100.0f
        );

        assertEquals("hot sauce", ingredient.getName());
    }

    @Test
    void getTypeShouldReturnCorrectType() {
        Ingredient ingredient = new Ingredient(
                IngredientType.FILLING,
                "cutlet",
                100.0f
        );

        assertEquals(IngredientType.FILLING, ingredient.getType());
    }
}