package mercator;

import java.util.List;
import java.util.Map;

public class CheckoutSystem {

    // Create two Items
    enum Product{
        APPLE,
        ORANGE
    }

    // Each item has its own price (Apple->60p, Orange->25p)
    private static final Map<Product,Integer> PRODUCT_PRICE = Map.of(
            Product.APPLE,60,
            Product.ORANGE,25);

    // Check the input String
    private static Product checkCase(String item) {
        if (item.equalsIgnoreCase("apple")) {
            return Product.APPLE;
        }

        if (item.equalsIgnoreCase("orange")) {
            return Product.ORANGE;
        }

        return null;
    }

    // Calculate the total of the existing products in shopping cart
    public static int calculateTotalPrice(List<String> items){
        int total = 0;
        for (String item: items){
           Product product = checkCase(item);
           if (product != null){
                total += PRODUCT_PRICE.get(product);
           }
        }
        return total;
    }

    // Convert p to pounds => start with £ and keep two digits
    public static String formatPrice(int totalPence) {
        return String.format("£%.2f", totalPence / 100.0);
    }

    public static void main(String[] args) {
        List<String> basket = List.of("Apple", "Apple", "Orange", "Apple");

        int total = calculateTotalPrice(basket);

        System.out.println(formatPrice(total)); // £2.05
    }
}