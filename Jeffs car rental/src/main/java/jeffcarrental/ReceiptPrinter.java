package jeffcarrental;

import java.math.BigDecimal;
import java.util.List;

public class ReceiptPrinter {

    private static final String HEADER_LINE = "-".repeat(60);

    public void printDailySummary(List<Rental> rentals) {
        PricingEngine engine = new PricingEngine();
        System.out.println("JEFF'S CAR RENTAL – DAILY SUMMARY");
        System.out.println(HEADER_LINE);

        double grandTotal = 0.0;

        int idx = 1;
        for (Rental rental : rentals) {
        	// Calculation of rental amount
            PricingEngine.RentalPrice price = engine.calculate(rental);
            //Print the receipt
            printVehicleSection(rental, price, idx++);
            grandTotal += price.totalCost().doubleValue();
        }

        System.out.println(HEADER_LINE);
        System.out.printf("GRAND TOTAL (all vehicles): CHF %.2f%n", grandTotal);
    }

    private void printVehicleSection(Rental rental, PricingEngine.RentalPrice price, int idx) {
        System.out.printf("VEHICLE %d: %s%n", idx, rental.getVehicleType().name());
        System.out.printf("  Distance driven: %d km%n", rental.getDistanceKm());
        if (rental.getCityKm() > 0) {
            System.out.printf("  City driving (Zurich): %d km%n", rental.getCityKm());
        }
        System.out.printf("  %s used: %.2f %s%n",
                rental.getVehicleType().isElectric() ? "Electricity (kWh)" : "Fuel (litres)",
                rental.getEnergyUsed(),
                rental.getVehicleType().isElectric() ? "kWh" : "L");

        System.out.println("  COST COMPONENTS:");
        System.out.printf("    Base distance: CHF %.2f%n", price.baseDistance());
        System.out.printf("    %s: CHF %.2f%n",
                rental.getVehicleType().isElectric() ? "Electricity" : "Fuel",
                price.fuelOrElectricity());

        appendIfNonZero("Motorway vignette", price.motorwayVignette());
        appendIfNonZero("Gubrist tunnel", price.gubristTunnel());
        appendIfNonZero("Zurich congestion", price.zurichCongestion());

        if (price.ecoBonus().compareTo(BigDecimal.ZERO) != 0) {
            System.out.printf("    ECO BONUS: -CHF %.2f%n", price.ecoBonus());
        }

        System.out.printf("  SUBTOTAL: CHF %.2f%n%n", price.totalCost());
    }

    private void appendIfNonZero(String label, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) != 0) {
            System.out.printf("    %s: CHF %.2f%n", label, amount);
        }
    }
}