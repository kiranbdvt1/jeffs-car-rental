package jeffcarrental;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DailySummaryTest {

    @Test
    void dailySummary_calculatesGrandTotalCorrectly() {
        List<Rental> rentals = Arrays.asList(
                new Rental(
                        VehicleType.E_VAN,
                        95,
                        0,
                        20.0,
                        true,
                        3,
                        false
                ),
                new Rental(
                        VehicleType.COMPACT_VAN,
                        40,
                        0,
                        5.0,
                        false,
                        0,
                        false
                ),
                new Rental(
                        VehicleType.LARGE_VAN,
                        180,
                        30,
                        15.0,
                        false,
                        0,
                        true
                )
        );

        DailySummary summary = new DailySummary(rentals);

        double expectedTotal = 77.00 + 32.55 + 248.25; // from PricingEngine tests
        assertEquals(expectedTotal, summary.getGrandTotal(), 0.001);
        assertEquals(3, summary.getRentals().size());
    }

    @Test
    void dailySummary_emptyRentals() {
        List<Rental> rentals = List.of();

        DailySummary summary = new DailySummary(rentals);

        assertEquals(0.00, summary.getGrandTotal(), 0.001);
        assertEquals(0, summary.getRentals().size());
    }

    @Test
    void dailySummary_singleRental() {
        Rental rental = new Rental(
				VehicleType.E_VAN,
                50,
                0,
                10.0,
                false,
                0,
                false
        );

        List<Rental> rentals = List.of(rental);
        DailySummary summary = new DailySummary(rentals);

        double expected = 30.00 + 3.00; // base 0.60 * 50 = 30, energy 0.30 * 10 = 3
        assertEquals(expected, summary.getGrandTotal(), 0.001);
        assertEquals(1, summary.getRentals().size());
    }
}
