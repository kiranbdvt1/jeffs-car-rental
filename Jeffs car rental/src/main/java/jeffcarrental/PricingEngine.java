package jeffcarrental;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PricingEngine {

    // Pricing constants
    private static final BigDecimal MOTORWAY_VIGNETTE_FEE = BigDecimal.valueOf(9.00);
    private static final BigDecimal GUBRIST_PER_PASSAGE = BigDecimal.valueOf(2.50);
    private static final BigDecimal ZURICH_CONGESTION_PER_KM = BigDecimal.valueOf(1.00);
    private static final BigDecimal ECO_BONUS = BigDecimal.valueOf(10.00);

    /**
     * Rich value object for the price breakdown of one rental.
     */
    public record RentalPrice(
            BigDecimal baseDistance,
            BigDecimal fuelOrElectricity,
            BigDecimal motorwayVignette,
            BigDecimal gubristTunnel,
            BigDecimal zurichCongestion,
            BigDecimal ecoBonus,
            BigDecimal subtotal
    ) {
        public BigDecimal totalCost() {
            BigDecimal total = baseDistance
                    .add(fuelOrElectricity)
                    .add(motorwayVignette)
                    .add(gubristTunnel)
                    .add(zurichCongestion);
            if (ecoBonus.compareTo(BigDecimal.ZERO) != 0) {
                total = total.subtract(ecoBonus);
            }
            return total.setScale(2);
        }
    }

    public RentalPrice calculate(Rental rental) {
        VehicleType vt = rental.getVehicleType();
        BigDecimal base = BigDecimal.valueOf(vt.getBasePerKm())
                .multiply(BigDecimal.valueOf(rental.getDistanceKm()));
        BigDecimal energy = BigDecimal.valueOf(vt.getEnergyPerUnit())
                .multiply(BigDecimal.valueOf(rental.getEnergyUsed()));

        BigDecimal motorway = BigDecimal.ZERO;
        if (rental.isHasMotorwayVignette()) {
            motorway = MOTORWAY_VIGNETTE_FEE;
        }

        BigDecimal gubrist = BigDecimal.ZERO;
        int paidPassages = Math.min(rental.getGubristPassages(), 2);
        gubrist = GUBRIST_PER_PASSAGE.multiply(BigDecimal.valueOf(paidPassages));

        BigDecimal zurich = BigDecimal.ZERO;
        if (rental.isHasZurichCongestionFee()) {
            zurich = ZURICH_CONGESTION_PER_KM.multiply(BigDecimal.valueOf(rental.getCityKm()));
        }

        BigDecimal eco = BigDecimal.ZERO;
        if (vt.isElectric() && isEligibleForEcoBonus(rental)) {
            eco = ECO_BONUS;
        }

        BigDecimal subtotal = base
                .add(energy)
                .add(motorway)
                .add(gubrist)
                .add(zurich);

        if (eco.compareTo(BigDecimal.ZERO) != 0) {
            subtotal = subtotal.subtract(eco);
        }

        subtotal = subtotal.setScale(2, RoundingMode.HALF_UP);

        return new RentalPrice(
                base.setScale(2, RoundingMode.HALF_UP),
                energy.setScale(2, RoundingMode.HALF_UP),
                motorway.setScale(2, RoundingMode.HALF_UP),
                gubrist.setScale(2, RoundingMode.HALF_UP),
                zurich.setScale(2, RoundingMode.HALF_UP),
                eco.setScale(2, RoundingMode.HALF_UP),
                subtotal
        );
    }

    private boolean isEligibleForEcoBonus(Rental rental) {
        if (!rental.getVehicleType().isElectric()) {
            return false;
        }
        if (rental.getDistanceKm() <= 80) {
            return false;
        }
        double kwUsedPer100km = (rental.getEnergyUsed() / rental.getDistanceKm()) * 100;
        return kwUsedPer100km <= 22.0;
    }
}