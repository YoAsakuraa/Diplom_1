package praktikum;

import org.junit.jupiter.api.Test;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BurgerTest {

    @Test
    void testSetBuns() {
        Burger burger = new Burger();
        Bun bun = new Bun("white bun", 100.0f);

        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @Test
    void testAddIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0f);

        burger.addIngredient(ingredient);

        assertTrue(burger.ingredients.contains(ingredient));
    }

    @Test
    void testRemoveIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0f);
        burger.addIngredient(ingredient);

        burger.removeIngredient(0);

        assertFalse(burger.ingredients.contains(ingredient));
    }

    @Test
    void testGetPrice() {
        // Используем моки
        Bun mockBun = mock(Bun.class);
        Ingredient mockIngredient = mock(Ingredient.class);

        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        float price = burger.getPrice();

        assertEquals(250.0f, price, 0.001f); // (100 * 2) + 50
        verify(mockBun).getPrice();
        verify(mockIngredient).getPrice();
    }

    @Test
    void testMoveIngredient() {
        Burger burger = new Burger();
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "sauce", 50.0f);
        Ingredient cutlet = new Ingredient(IngredientType.FILLING, "cutlet", 100.0f);

        burger.addIngredient(sauce);
        burger.addIngredient(cutlet);

        burger.moveIngredient(0, 1);

        assertEquals(cutlet, burger.ingredients.get(0));
        assertEquals(sauce, burger.ingredients.get(1));
    }

    @Test
    void testGetReceipt() {
        Burger burger = new Burger();
        Bun bun = new Bun("black bun", 100.0f);
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 50.0f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("black bun"));
        assertTrue(receipt.contains("hot sauce"));
        assertTrue(receipt.contains("250")); // (100 * 2) + 50
    }
}