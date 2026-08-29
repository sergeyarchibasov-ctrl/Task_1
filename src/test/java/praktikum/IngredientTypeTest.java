package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class IngredientTypeTest {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    void ingredientTypeShouldNotBeNull(IngredientType ingredientType) {
        assertNotNull(ingredientType);
    }
}