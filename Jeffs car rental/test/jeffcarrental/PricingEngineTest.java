package jeffcarrental;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PricingEngineTest {

    private final PricingEngine engine = new PricingEngine();

    @Test
    void electricVan_normalJourney_eligibleForEcoBonus() {
        Rental rental = new Rental(
                VehicleType.E_VAN,
                95,
                0,
                20.0,
                true,
                3,
                false
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(57.00, price.baseDistance().doubleValue(), 0.001);
        assertEquals(6.00, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(9.00, price.motorwayVignette().doubleValue(), 0.001);
        assertEquals(5.00, price.gubristTunnel().doubleValue(), 0.001);
        assertEquals(0.00, price.zurichCongestion().doubleValue(), 0.001);
        assertEquals(10.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(77.00, price.totalCost().doubleValue(), 0.001);
    }

    @Test
    void compactVan_fuelOnly() {
        Rental rental = new Rental(
                VehicleType.COMPACT_VAN,
                40,
                0,
                5.0,
                false,
                0,
                false
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(32.80, price.baseDistance().doubleValue(), 0.001);
        assertEquals(9.75, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(0.00, price.motorwayVignette().doubleValue(), 0.001);
        assertEquals(0.00, price.gubristTunnel().doubleValue(), 0.001);
        assertEquals(0.00, price.zurichCongestion().doubleValue(), 0.001);
        assertEquals(0.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(42.55, price.totalCost().doubleValue(), 0.001);
    }

    @Test
    void largeVan_zurichCongestion() {
        Rental rental = new Rental(
                VehicleType.LARGE_VAN,
                180,
                30,
                15.0,
                false,
                0,
                true
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(189.00, price.baseDistance().doubleValue(), 0.001);
        assertEquals(29.25, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(0.00, price.motorwayVignette().doubleValue(), 0.001);
        assertEquals(0.00, price.gubristTunnel().doubleValue(), 0.001);
        assertEquals(30.00, price.zurichCongestion().doubleValue(), 0.001);
        assertEquals(0.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(248.25, price.totalCost().doubleValue(), 0.001);
    }

    @Test
    void gubristTunnel_freeAfterTwoPassages() {
        Rental rental = new Rental(
                VehicleType.COMPACT_VAN,
                100,
                0,
                10.0,
                false,
                5,
                false
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(82.00, price.baseDistance().doubleValue(), 0.001);
        assertEquals(19.50, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(0.00, price.motorwayVignette().doubleValue(), 0.001);
        assertEquals(5.00, price.gubristTunnel().doubleValue(), 0.001);   // 2 passages only
        assertEquals(0.00, price.zurichCongestion().doubleValue(), 0.001);
        assertEquals(0.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(106.50, price.totalCost().doubleValue(), 0.001);
    }

    @Test
    void electricVan_notEligibleForEcoBonus_distanceTooLow() {
        Rental rental = new Rental(
                VehicleType.E_VAN,
                70,                         // ≤ 80
                0,
                15.0,
                false,
                0,
                false
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(42.00, price.baseDistance().doubleValue(), 0.001);
        assertEquals(4.50, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(0.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(46.50, price.totalCost().doubleValue(), 0.001);
    }

    @Test
    void electricVan_notEligibleForEcoBonus_consumptionTooHigh() {
        Rental rental = new Rental(
                VehicleType.E_VAN,
                100,
                0,
                25.0,                       // 25 kWh/100 km > 22
                false,
                0,
                false
        );

        PricingEngine.RentalPrice price = engine.calculate(rental);

        assertEquals(60.00, price.baseDistance().doubleValue(), 0.001);
        assertEquals(7.50, price.fuelOrElectricity().doubleValue(), 0.001);
        assertEquals(0.00, price.ecoBonus().doubleValue(), 0.001);
        assertEquals(67.50, price.totalCost().doubleValue(), 0.001);
    }
}