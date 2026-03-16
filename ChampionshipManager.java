package main;
import java.util.*;

/**
 * Singleton manager for the rally championship.
 * Guarantees a single shared state for drivers and race results throughout
 * the application's lifetime.
 *
 * <p>Demonstrates:
 * <ul>
 *   <li>Singleton pattern – private constructor + static {@code getInstance()}</li>
 *   <li>Static data members – {@code totalDrivers} and {@code totalRaces}</li>
 *   <li>Dependency Inversion – depends on the {@link RaceResult} abstraction,
 *       not on {@link RallyRaceResult} directly</li>
 * </ul>
 */
public class ChampionshipManager {

    /** The single instance of this class. */
    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RaceResult> races;

    /** Tracks the total number of registered drivers across the championship. */
    private static int totalDrivers = 0;

    /** Tracks the total number of races added to the championship. */
    private static int totalRaces = 0;

    /** Private constructor prevents external instantiation. */
    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races   = new ArrayList<>();
    }

    /**
     * Returns the single {@code ChampionshipManager} instance,
     * creating it lazily on the first call.
     *
     * @return the singleton instance
     */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Registers a new driver in the championship.
     *
     * @param driver the driver to register
     */
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    /**
     * Adds a completed race result to the championship record.
     *
     * @param result a {@link RaceResult} implementation (interface dependency)
     */
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    /**
     * Returns drivers sorted by total points descending (championship standings).
     *
     * @return sorted list of drivers
     */
    public static List<Driver> getDriverStandings(List<Driver> drivers) {
        List<Driver> sorted = new ArrayList<>(drivers);
        sorted.sort((a, b) -> b.getPoints() - a.getPoints());
        return sorted;
    }

    /**
     * Finds and returns the driver currently leading the championship.
     *
     * @return the leading driver, or {@code null} if no drivers are registered
     */
    public static Driver getLeadingDriver(List<Driver> drivers) {
        return drivers.stream()
                .max(Comparator.comparingInt(Driver::getPoints))
                .orElse(null);
    }

    /**
     * Calculates the sum of all points awarded across every race and driver.
     *
     * @param drivers list of all registered drivers
     * @return total championship points
     */
    public static int getTotalChampionshipPoints(List<Driver> drivers) {
        return drivers.stream().mapToInt(Driver::getPoints).sum();
    }

    /** @return all registered drivers (unordered) */
    public List<Driver> getDrivers() { return drivers; }

    /** @return all recorded race results */
    public List<RaceResult> getRaces() { return races; }

    /** @return the running count of registered drivers */
    public static int getTotalDrivers() { return totalDrivers; }

    /** @return the running count of completed races */
    public static int getTotalRaces() { return totalRaces; }
}
