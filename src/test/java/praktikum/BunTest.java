package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @Test
    void getNameShouldReturnCorrectName() {
        Bun bun = new Bun("black bun", 100.0f);

        assertEquals("black bun", bun.getName());
    }

    @Test
    void getPriceShouldReturnCorrectPrice() {
        Bun bun = new Bun("black bun", 100.0f);

        assertEquals(100.0f, bun.getPrice());
    }
}