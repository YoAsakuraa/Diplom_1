import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import praktikum.Bun;
import praktikum.Database;
import praktikum.Ingredient;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DataBaseTest {

    private Database database;

    @BeforeEach
    void setUp() {
        database = new Database();
    }

    @Test
    void testAvailableBuns() {
        List<Bun> buns = database.availableBuns();

        assertNotNull(buns);
        assertEquals(3, buns.size());
        assertEquals("black bun", buns.get(0).getName());
    }

    @Test
    void testAvailableIngredients() {
        List<Ingredient> ingredients = database.availableIngredients();

        assertNotNull(ingredients);
        assertEquals(6, ingredients.size());
        assertEquals("hot sauce", ingredients.get(0).getName());
        assertEquals("cutlet", ingredients.get(3).getName());
    }
}