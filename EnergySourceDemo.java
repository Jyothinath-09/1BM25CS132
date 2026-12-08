abstract class EnergySource {
    protected String sourceId;
    protected String sourceName;
    protected double energyGeneratedKWh;

    public EnergySource(String sourceId, String sourceName, double energyGeneratedKWh) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGeneratedKWh = energyGeneratedKWh;
    }

    public abstract double calculateEfficiency();

    public void displayDetails() {
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.printf("Energy Generated : %.2f kWh%n", energyGeneratedKWh);
        System.out.printf("Efficiency       : %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    public SolarEnergy(String sourceId, String sourceName, double energyGeneratedKWh) {
        super(sourceId, sourceName, energyGeneratedKWh);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGeneratedKWh / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    public WindEnergy(String sourceId, String sourceName, double energyGeneratedKWh) {
        super(sourceId, sourceName, energyGeneratedKWh);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGeneratedKWh / 8000.0) * 100.0;
    }
}

public class EnergySourceDemo {
    public static void main(String[] args) {
        // Dynamic method dispatch using EnergySource reference
        EnergySource source;

        source = new SolarEnergy("SOL-101", "Rooftop Solar Array", 3750.0);
        System.out.println("=== Solar Energy Source ===");
        source.displayDetails();

        System.out.println();

        source = new WindEnergy("WND-202", "Coastal Wind Turbine", 6400.0);
        System.out.println("=== Wind Energy Source ===");
        source.displayDetails();
    }
}
