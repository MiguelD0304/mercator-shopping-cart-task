package mercator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutSystemTest {

    /* Without Offer
    @Test
    void shouldCalculateTotalPriceCorrectly() {
        List<String> basket = List.of("Apple", "Apple", "Orange", "Apple");

        int total = CheckoutSystem.calculateTotalPrice(basket);
        String formatted = CheckoutSystem.formatPrice(total);

        assertEquals(205, total);
        assertEquals("£2.05", formatted);
    }*/

    @Test
    void shouldApplyBuyOneGetOneFreeForApples() {
        List<String> basket = List.of("Apple", "Apple", "Apple", "Apple");

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(120, total); //60+60
    }

    @Test
    void shouldApplyThreeForTwoForOranges() {
        List<String> basket = List.of("Orange", "Orange", "Orange");

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(50, total); //25*2
    }

    @Test
    void shouldApplyOffersTogether() {
        List<String> basket = List.of(
                "Apple", "Apple",
                "Orange", "Orange", "Orange"
        );

        int total = CheckoutSystem.calculateTotalPrice(basket);

        assertEquals(110, total); //50+60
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