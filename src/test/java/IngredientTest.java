import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest  {

    @Test
    void testGetName() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0f);
        assertEquals("hot sauce", ingredient.getName());
    }

    @Test
    void testGetPrice() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "cutlet", 150.0f);
        assertEquals(150.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    void testGetType() {
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0f);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "cutlet", 150.0f);

        assertEquals(IngredientType.SAUCE, sauce.getType());
        assertEquals(IngredientType.FILLING, filling.getType());
    }

    @ParameterizedTest
    @MethodSource("ingredientDataProvider")
    void testConstructorWithDifferentData(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice(), 0.001f);
    }

    private static Stream<Arguments> ingredientDataProvider() {
        return Stream.of(
                Arguments.of(IngredientType.SAUCE, "hot sauce", 100.0f),
                Arguments.of(IngredientType.SAUCE, "sour cream", 0.0f),
                Arguments.of(IngredientType.FILLING, "cutlet", 150.5f),
                Arguments.of(IngredientType.FILLING, "dinosaur", 999.99f)
        );
    }
}