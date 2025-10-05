
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;
import praktikum.Burger;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BurgerTest {


    @ParameterizedTest(name = "Булочка: {0}, цена: {1}")
    @MethodSource("bunDataProvider")
    void testSetBuns_SetsBunCorrectly(String name, float price) {
        // Arrange
        Burger burger = new Burger();
        Bun bun = new Bun(name,price);

        // Act
        burger.setBuns(bun);

        //Assert
        assertEquals(bun, burger.bun , "Значение в переменной класса Bun и Burger успешно проставлены");

    }

    @Test
    void testConstructorAndGettersIntegration() {

    }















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
