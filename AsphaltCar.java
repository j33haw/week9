package main;
/**
 * A rally car optimised for asphalt surfaces.
 * Demonstrates the Liskov Substitution Principle: interchangeable
 * with any RallyCar reference without affecting correctness.
 */
public class AsphaltCar extends RallyCar {

    /** Aerodynamic downforce in Newtons, crucial on tarmac. */
    private double downforce;

    /**
     * Constructs an AsphaltCar.
     *
     * @param make       manufacturer name
     * @param model      model name
     * @param horsepower engine output in horsepower
     * @param downforce  aerodynamic downforce in Newtons
     */
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    /** @return the aerodynamic downforce in Newtons */
    public double getDownforce() { return downforce; }

    /**
     * Asphalt performance formula: horsepower * 1.8 + downforce * 0.2.
     * High downforce matters more on fast tarmac stages.
     *
     * @return asphalt performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 1.8 + downforce * 0.2;
    }
}
