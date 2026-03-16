package main;
/**
 * Abstract base class for all rally cars.
 * Follows Open/Closed Principle - open for extension (new car types),
 * closed for modification (base behaviour is stable).
 */
public abstract class RallyCar {

    private String make;
    private String model;
    private int horsepower;

    /**
     * Constructs a RallyCar with basic specifications.
     *
     * @param make       the manufacturer name
     * @param model      the model name
     * @param horsepower engine output in horsepower
     */
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    /** @return the car manufacturer */
    public String getMake() { return make; }

    /** @return the car model */
    public String getModel() { return model; }

    /** @return the engine horsepower */
    public int getHorsepower() { return horsepower; }

    /**
     * Calculates a surface-specific performance rating.
     * Each subclass provides its own algorithm (Open/Closed + LSP).
     *
     * @return performance rating as a double
     */
    public abstract double calculatePerformance();
}
