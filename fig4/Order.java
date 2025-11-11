package fig4;

import java.time.LocalDate;

public class Order {
    private double total;
    private double totalWeight;
    private Shipping shippingType;

    public Order(double total, double totalWeight) {
        this.total = total;
        this.totalWeight = totalWeight;
    }

    public double getTotal() {
        return total;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public void setShippingType(Shipping shippingType) {
        this.shippingType = shippingType;
    }

    public double getShippingCost() {
        if (shippingType == null) {
            return 0.0;
        }
        return shippingType.getCost(this);
    }

    public LocalDate getShippingDate() {
        if (shippingType == null) {
            return null;
        }
        return shippingType.getDate(this);
    }
}
