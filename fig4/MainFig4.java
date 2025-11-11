package fig4;

import java.time.format.DateTimeFormatter;

public class MainFig4 {
    public static void main(String[] args) {
        Order smallOrder = new Order(50.0, 5.0);
        System.out.println("Small Order (Total: $50, Weight: 5kg)");

        smallOrder.setShippingType(new Ground());
        System.out.printf("Ground Shipping Cost: $%.2f%n", smallOrder.getShippingCost());
        System.out.println("Ground Shipping Arrival: " + smallOrder.getShippingDate().format(DateTimeFormatter.ISO_LOCAL_DATE));

        smallOrder.setShippingType(new Air());
        System.out.printf("Air Shipping Cost: $%.2f%n", smallOrder.getShippingCost());
        System.out.println("Air Shipping Arrival: " + smallOrder.getShippingDate().format(DateTimeFormatter.ISO_LOCAL_DATE));

        Order largeOrder = new Order(150.0, 20.0);
        System.out.println("\nLarge Order (Total: $150, Weight: 20kg)");

        largeOrder.setShippingType(new Ground());
        System.out.printf("Ground Shipping Cost: $%.2f%n", largeOrder.getShippingCost());
    }
}