package jeffcarrental;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Rental> rentals = List.of(
                new Rental(
                        VehicleType.E_VAN,   // 1. Electric van
                        95,                         // 95 km
                        0,                          // no city km (motorway only)
                        20.0,                       // 20 kWh
                        true,                       // motorway vignette
                        3,                          // gubrist tunnel x3
                        false                       // no Zurich congestion
                ),
                new Rental(
                        VehicleType.COMPACT_VAN,    // 2. Compact van
                        40,                         // 40 km
                        0,                          // no city km
                        5.0,                        // 5 L fuel
                        false,                      // no motorway vignette
                        0,                          // no tunnel
                        false                       // no congestion
                ),
                new Rental(
                        VehicleType.LARGE_VAN,      // 3. Large van
                        180,                        // 180 km
                        30,                         // 30 km in Zurich city
                        15.0,                       // 15 L fuel
                        false,                      // no vignette
                        0,                          // no tunnel
                        true                        // city congestion applies
                )
        );

        ReceiptPrinter printer = new ReceiptPrinter();
        printer.printDailySummary(rentals);
    }
}