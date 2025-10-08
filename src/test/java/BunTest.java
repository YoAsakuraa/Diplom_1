import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;

import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    @Test
    void testGetName() {
        Bun bun = new Bun("white bun", 100.0f);
        assertEquals("white bun", bun.getName());
    }

    @Test
    void testGetPrice() {
        Bun bun = new Bun("black bun", 150.5f);
        assertEquals(150.5f, bun.getPrice(), 0.001f);
    }

    @ParameterizedTest
    @MethodSource("bunDataProvider")
    void testConstructorWithDifferentData(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
        assertEquals(price, bun.getPrice(), 0.001f);
    }

    private static Stream<Arguments> bunDataProvider() {
        return Stream.of(
                Arguments.of("white bun", 100.0f),
                Arguments.of("", 0.0f),
                Arguments.of("special bun", 999.99f)
        );
    }
}