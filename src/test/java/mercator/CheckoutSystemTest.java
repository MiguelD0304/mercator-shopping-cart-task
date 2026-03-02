package mercator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutSystemTest {

    @Test
    void shouldCalculateTotalPriceCorrectly() {
        List<String> basket = List.of("Apple", "Apple", "Orange", "Apple");

        int total = CheckoutSystem.calculateTotalPrice(basket);
        String formatted = CheckoutSystem.formatPrice(total);

        assertEquals(205, total);
        assertEquals("£2.05", formatted);
    }

    @Test
    void shouldHandleLowerCaseInput() {
        List<String> basket = List.of("apple", "orange");

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(85, total);
    }

    @Test
    void shouldIgnoreUnknownItems() {
        List<String> basket = List.of("Apple", "Banana", "Orange");

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(85, total);
    }

    @Test
    void shouldReturnZeroForEmptyBasket() {
        List<String> basket = List.of();

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(0, total);
    }
}