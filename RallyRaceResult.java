package main;
import java.util.*;

/**
 * Concrete implementation of {@link RaceResult} for a single rally event.
 * Stores the race name, location, finishing order, and points per driver.
 */
public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;

    /**
     * Insertion-ordered map: driver → points, ordered by finishing position
     * (first entry = position 1).
     */
    private Map<Driver, Integer> results;

    /**
     * Constructs a RallyRaceResult for a named event at a given location.
     *
     * @param raceName name of the rally (e.g. "Rally Finland")
     * @param location host city / country (e.g. "Jyväskylä")
     */
    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
    }

    /** @return the race name */
    public String getRaceName() { return raceName; }

    /** @return the race location */
    public String getLocation() { return location; }

    /**
     * Records a driver's result and immediately adds the points to their
     * running championship total.
     *
     * @param driver   finishing driver
     * @param position finishing position (used for display; order of insertion
     *                 reflects the actual finishing sequence)
     * @param points   championship points to award
     */
    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    /**
     * Returns drivers in insertion (finishing) order.
     *
     * @return ordered list of drivers
     */
    @Override
    public List<Driver> getResults() {
        return new ArrayList<>(results.keySet());
    }
}
