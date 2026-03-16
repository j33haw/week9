
package main;
/**
 * Represents a rally driver in the championship.
 * Follows Single Responsibility Principle - only manages driver data.
 */
public class Driver {

    private String name;
    private String country;
    private int points;
    private RallyCar car;

    /**
     * Constructs a Driver with a name, country, and assigned car.
     *
     * @param name    the driver's full name
     * @param country the driver's country of origin
     * @param car     the rally car assigned to this driver
     */
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = 0;
        this.car = car;
    }

    /** @return the driver's name */
    public String getName() { return name; }

    /** @return the driver's country */
    public String getCountry() { return country; }

    /** @return the driver's total championship points */
    public int getPoints() { return points; }

    /** @return the driver's current rally car */
    public RallyCar getCar() { return car; }

    /**
     * Replaces the driver's current car (e.g. when switching surface type).
     *
     * @param car the new rally car
     */
    public void setCar(RallyCar car) { this.car = car; }

    /**
     * Adds points to the driver's total after a race finish.
     *
     * @param points the number of points to add
     */
    public void addPoints(int points) { this.points += points; }
}
