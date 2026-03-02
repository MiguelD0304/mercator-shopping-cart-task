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
        int appleCount = 0;
        int orangeCount = 0;
        for (String item: items){
           Product product = checkCase(item);
           if (product == Product.APPLE){
               appleCount++;
           } else if (product == Product.ORANGE){
               orangeCount++;
           }
        }

        // Step 2 change: We need to get the number of oranges and apples and then apply the offer
        int appleTotalPrice = calculateApplePrice(appleCount);
        int orangeTotalPrice = calculateOrangePrice(orangeCount);
        return appleTotalPrice+orangeTotalPrice;
    }

    /*
        Buy one, get one apple free.
        1/2/3/4 apples -> pay 1/1/2/2 price.
        We pay the amount of apples / 2 and add the remaining single apple if exists.
     */
    public static int calculateApplePrice(int appleCount){
        int amountToPay = appleCount/2 + appleCount%2;
        return amountToPay * PRODUCT_PRICE.get(Product.APPLE);
    }

    /*
        Buy 3 oranges and pay 2 oranges
        1/2/3/4/5/6/7 oranges -> pay 1/2/2/3/4/4/5 price
        We pay the amount of (oranges/3)*2 and add the remaining one or two oranges if exist.
     */
    public static int calculateOrangePrice(int orangeCount){
        int amountToPay = (orangeCount/3)*2 + orangeCount%3;
        return amountToPay * PRODUCT_PRICE.get(Product.ORANGE);
    }

    // Convert p to pounds => start with £ and keep two digits
    public static String formatPrice(int totalPence) {
        return String.format("£%.2f", totalPence / 100.0);
    }


    public static void main(String[] args) {
        List<String> basket = List.of("Apple", "Apple", "Orange", "Apple");

        int total = calculateTotalPrice(basket);

        System.out.println(formatPrice(total)); // 60+60+25=£1.45
    }
}