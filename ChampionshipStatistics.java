package main;
import java.util.*;

/**
 * Utility class providing static statistical methods for the championship.
 * All methods are stateless and operate only on the data passed to them,
 * following the Single Responsibility Principle.
 */
public class ChampionshipStatistics {

    /** Private constructor – this class is not meant to be instantiated. */
    private ChampionshipStatistics() {}

    /**
     * Calculates the mean championship points across all drivers.
     *
     * @param drivers list of registered drivers
     * @return average points per driver, or 0.0 if the list is empty
     */
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) return 0.0;
        int total = drivers.stream().mapToInt(Driver::getPoints).sum();
        return (double) total / drivers.size();
    }

    /**
     * Finds the country with the most total championship points.
     * In a tie the first country encountered retains the title.
     *
     * @param drivers list of registered drivers
     * @return name of the most successful country, or "N/A" if list is empty
     */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver d : drivers) {
            countryPoints.merge(d.getCountry(), d.getPoints(), Integer::sum);
        }
        return countryPoints.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }

    /**
     * Returns the total number of races held so far.
     * Delegates to the static counter maintained by {@link ChampionshipManager}.
     *
     * @return total races held
     */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRaces();
    }
}
