import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BurgerTest {

    private Burger burger;
    private Bun mockBun;
    private Ingredient mockSauce;
    private Ingredient mockFilling;

    @BeforeEach
    void setUp() {
        burger = new Burger();
        mockBun = mock(Bun.class);
        mockSauce = mock(Ingredient.class);
        mockFilling = mock(Ingredient.class);


        when(mockBun.getName()).thenReturn("test bun");
        when(mockBun.getPrice()).thenReturn(100.0f);

        when(mockSauce.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauce.getName()).thenReturn("test sauce");
        when(mockSauce.getPrice()).thenReturn(50.0f);

        when(mockFilling.getType()).thenReturn(IngredientType.FILLING);
        when(mockFilling.getName()).thenReturn("test filling");
        when(mockFilling.getPrice()).thenReturn(75.0f);
    }

    @Test
    void testSetBuns() {
        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun);
    }

    @Test
    void testAddIngredient() {
        burger.addIngredient(mockSauce);
        assertTrue(burger.ingredients.contains(mockSauce));
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    void testRemoveIngredient() {
        burger.addIngredient(mockSauce);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    void testMoveIngredient() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        // Изначальный порядок: [sauce, filling]
        assertEquals(mockSauce, burger.ingredients.get(0));
        assertEquals(mockFilling, burger.ingredients.get(1));

        burger.moveIngredient(0, 1);

        // После перемещения: [filling, sauce]
        assertEquals(mockFilling, burger.ingredients.get(0));
        assertEquals(mockSauce, burger.ingredients.get(1));
    }

    @Test
    void testGetPrice() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        float price = burger.getPrice();

        // (100 * 2) + 50 + 75 = 325
        assertEquals(325.0f, price, 0.001f);

        // Проверяем взаимодействия
        verify(mockBun, times(1)).getPrice();
        verify(mockSauce).getPrice();
        verify(mockFilling).getPrice();
    }

    @Test
    void testGetPriceWithOnlyBun() {
        burger.setBuns(mockBun);

        float price = burger.getPrice();

        assertEquals(200.0f, price, 0.001f); // 100 * 2
        verify(mockBun, times(1)).getPrice();
    }

    @Test
    void testGetReceipt() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);

        String receipt = burger.getReceipt();

        assertAll(
                () -> assertTrue(receipt.contains("test bun")),
                () -> assertTrue(receipt.contains("test sauce")),
                () -> assertTrue(receipt.contains("sauce")),
                () -> assertTrue(receipt.contains("250")),
                () -> assertTrue(receipt.contains("Price:"))
        );
    }

    @Test
    void testGetReceiptWithMultipleIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        String receipt = burger.getReceipt();

        assertAll(
                () -> assertTrue(receipt.contains("test bun")),
                () -> assertTrue(receipt.contains("test sauce")),
                () -> assertTrue(receipt.contains("test filling")),
                () -> assertTrue(receipt.contains("sauce")),
                () -> assertTrue(receipt.contains("filling")),
                () -> assertTrue(receipt.contains("325,0"))
        );
    }

    @Test
    void testRemoveIngredientInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () ->
                burger.removeIngredient(0));
    }

    @Test
    void testMoveIngredientInvalidIndex() {
        burger.addIngredient(mockSauce);

        assertThrows(IndexOutOfBoundsException.class, () ->
                burger.moveIngredient(0, 2));
    }
}