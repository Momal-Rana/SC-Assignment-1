package fig4;

import java.time.LocalDate;

public class Air implements Shipping {
    @Override
    public double getCost(Order order) {
        return Math.max(25, order.getTotalWeight() * 5);
    }

    @Override
    public LocalDate getDate(Order order) {
        return LocalDate.now().plusDays(2);
    }
}