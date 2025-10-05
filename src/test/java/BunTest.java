package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    // Параметризованный тест для getName()
    @ParameterizedTest(name = "Булочка: {0}, цена: {1}")
    @MethodSource("bunDataProvider")
    void testGetName(String name, float price) {
        // Arrange
        Bun bun = new Bun(name, price);

        // Act
        String actualName = bun.getName();

        // Assert
        assertEquals(name, actualName, "Название булочки должно соответствовать переданному в конструктор");
    }

    // Параметризованный тест для getPrice()
    @ParameterizedTest(name = "Булочка: {0}, цена: {1}")
    @MethodSource("bunDataProvider")
    void testGetPrice(String name, float price) {
        // Arrange
        Bun bun = new Bun(name, price);

        // Act
        float actualPrice = bun.getPrice();

        // Assert
        assertEquals(price, actualPrice, 0.001f, "Цена булочки должна соответствовать переданной в конструктор");
    }

    // Обычный тест (без параметризации) для интеграционной проверки
    @Test
    void testConstructorAndGettersIntegration() {
        // Arrange
        String expectedName = "integrated bun";
        float expectedPrice = 200.0f;

        // Act
        Bun bun = new Bun(expectedName, expectedPrice);

        // Assert
        assertAll("Проверка всех геттеров",
                () -> assertEquals(expectedName, bun.getName(), "getName() должен возвращать корректное имя"),
                () -> assertEquals(expectedPrice, bun.getPrice(), 0.001f, "getPrice() должен возвращать корректную цену")
        );
    }

    // Провайдер тестовых данных
    private static Stream<Arguments> bunDataProvider() {
        return Stream.of(
                Arguments.of("white bun", 100.0f),           // нормальный случай
                Arguments.of("black bun", 150.5f),           // дробная цена
                Arguments.of("", 0.0f),                      // пустое название
                Arguments.of("special bun with long name", 999.99f), // длинное название
                Arguments.of(null, -10.0f)                   // негативный случай
        );
    }
}