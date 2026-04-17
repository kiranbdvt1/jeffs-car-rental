package jeffcarrental;

public class Rental {
    private final VehicleType vehicleType;
    private final int distanceKm;
    private final int cityKm;
    private final double energyUsed;
    private final boolean hasMotorwayVignette;
    private final int gubristPassages;
    private final boolean hasZurichCongestionFee;

    public Rental(
            VehicleType vehicleType,
            int distanceKm,
            int cityKm,
            double energyUsed,
            boolean hasMotorwayVignette,
            int gubristPassages,
            boolean hasZurichCongestionFee
    ) {
        if (distanceKm < 0 || cityKm < 0 || energyUsed < 0 || gubristPassages < 0) {
            throw new IllegalArgumentException("All numeric values must be non‑negative.");
        }
        this.vehicleType = vehicleType;
        this.distanceKm = distanceKm;
        this.cityKm = cityKm;
        this.energyUsed = energyUsed;
        this.hasMotorwayVignette = hasMotorwayVignette;
        this.gubristPassages = gubristPassages;
        this.hasZurichCongestionFee = hasZurichCongestionFee;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    public int getCityKm() {
        return cityKm;
    }

    public double getEnergyUsed() {
        return energyUsed;
    }

    public boolean isHasMotorwayVignette() {
        return hasMotorwayVignette;
    }

    public int getGubristPassages() {
        return gubristPassages;
    }

    public boolean isHasZurichCongestionFee() {
        return hasZurichCongestionFee;
    }

   
}