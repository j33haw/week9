package main;
/**
 * A rally car optimised for gravel surfaces.
 * Demonstrates the Liskov Substitution Principle: can be used
 * anywhere a RallyCar is expected without breaking behaviour.
 */
public class GravelCar extends RallyCar {

    /** Long-travel suspension suited to rough gravel stages (mm). */
    private double suspensionTravel;

    /**
     * Constructs a GravelCar.
     *
     * @param make            manufacturer name
     * @param model           model name
     * @param horsepower      engine output in horsepower
     * @param suspensionTravel suspension travel in millimetres
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /** @return the suspension travel in mm */
    public double getSuspensionTravel() { return suspensionTravel; }

    /**
     * Gravel performance formula: horsepower * 1.5 + suspensionTravel * 0.3.
     * Higher suspension travel improves gravel handling.
     *
     * @return gravel performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 1.5 + suspensionTravel * 0.3;
    }
}
