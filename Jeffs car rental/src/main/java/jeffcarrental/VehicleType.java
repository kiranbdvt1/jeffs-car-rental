package jeffcarrental;

public enum VehicleType {
    COMPACT_VAN(0.82, 1.95),
    LARGE_VAN(1.05, 1.95),
    E_VAN(0.60, 0.30);

    private final double basePerKm;
    private final double energyPerUnit;  // per litre (fuel) or per kWh (electric)

    VehicleType(double basePerKm, double energyPerUnit) {
        this.basePerKm = basePerKm;
        this.energyPerUnit = energyPerUnit;
    }

    public double getBasePerKm() {
        return basePerKm;
    }

    public double getEnergyPerUnit() {
        return energyPerUnit;
    }

    public boolean isElectric() {
        return this == E_VAN;
    }
}