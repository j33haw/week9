package main;
import java.util.List;

/**
 * Interface defining the contract for recording and retrieving race results.
 * Demonstrates the Interface Segregation Principle: clients only depend on
 * the race-result behaviour they actually need.
 */
public interface RaceResult {

    /**
     * Records a driver's finishing position and points earned in this race.
     *
     * @param driver   the driver who finished
     * @param position finishing position (1 = winner)
     * @param points   championship points awarded
     */
    void recordResult(Driver driver, int position, int points);

    /**
     * Returns the championship points awarded to a specific driver.
     *
     * @param driver the driver to look up
     * @return points earned, or 0 if not found
     */
    int getDriverPoints(Driver driver);

    /**
     * Returns the ordered list of drivers as they finished.
     *
     * @return list of drivers sorted by finishing position
     */
    List<Driver> getResults();
}
