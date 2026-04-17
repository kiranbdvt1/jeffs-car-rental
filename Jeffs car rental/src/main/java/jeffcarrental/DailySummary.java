package jeffcarrental;

import java.util.List;

public class DailySummary {

    private final List<Rental> rentals;
    private final double grandTotal;

    public DailySummary(List<Rental> rentals) {
        this.rentals = rentals;
        PricingEngine engine = new PricingEngine();
        double sum = 0.0;
        for (Rental r : rentals) {
            sum += engine.calculate(r).totalCost().doubleValue();
        }
        this.grandTotal = sum;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    @Override
    public String toString() {
        // (for this spec we just use printDailySummary for screen output)
        return "DailySummary{" +
                "rentals.size=" + rentals.size() +
                ", grandTotal=CHF " + String.format("%.2f", grandTotal) +
                '}';
    }
}