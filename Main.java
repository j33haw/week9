package main;
import java.util.List;
import java.util.Locale;

/**
 * Entry point for the Rally Championship Management System.
 * Demonstrates the Singleton pattern, car switching, race simulation,
 * standings, and statistics as required by the specification.
 */
public class Main {

    public static void main(String[] args) {

        // ── 1. Obtain the singleton ChampionshipManager ──────────────────────
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // ── 2. Create cars (Dependency Injection into Driver) ─────────────────
        // Gravel cars for Rally Finland
        GravelCar ogierGravel    = new GravelCar("Toyota", "GR Yaris Rally1", 380, 210.0);
        GravelCar rovapGravel    = new GravelCar("Toyota", "GR Yaris Rally1", 380, 215.0);
        GravelCar tanakGravel    = new GravelCar("Hyundai", "i20 N Rally1",   370, 200.0);
        GravelCar neuvilleGravel = new GravelCar("Hyundai", "i20 N Rally1",   370, 205.0);

        // Asphalt cars for Monte Carlo
        AsphaltCar ogierAsphalt    = new AsphaltCar("Toyota", "GR Yaris Rally1", 380, 450.0);
        AsphaltCar rovapAsphalt    = new AsphaltCar("Toyota", "GR Yaris Rally1", 380, 460.0);
        AsphaltCar tanakAsphalt    = new AsphaltCar("Hyundai", "i20 N Rally1",   370, 440.0);
        AsphaltCar neuvilleAsphalt = new AsphaltCar("Hyundai", "i20 N Rally1",   370, 455.0);

        // ── 3. Create and register drivers ───────────────────────────────────
        Driver ogier    = new Driver("Sébastien Ogier",  "France",  ogierGravel);
        Driver rovap    = new Driver("Kalle Rovanperä",  "Finland", rovapGravel);
        Driver tanak    = new Driver("Ott Tänak",        "Estonia", tanakGravel);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", neuvilleGravel);

        manager.registerDriver(ogier);
        manager.registerDriver(rovap);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // ── 4. Race 1: Rally Finland (Gravel) ─────────────────────────────────
        RallyRaceResult finlandResult =
                new RallyRaceResult("Rally Finland", "Jyväskylä");
        finlandResult.recordResult(ogier,    1, 25);
        finlandResult.recordResult(tanak,    2, 18);
        finlandResult.recordResult(rovap,    3, 15);
        finlandResult.recordResult(neuville, 4, 12);
        manager.addRaceResult(finlandResult);

        // ── 5. Switch all drivers to asphalt cars before Race 2 ──────────────
        ogier.setCar(ogierAsphalt);
        rovap.setCar(rovapAsphalt);
        tanak.setCar(tanakAsphalt);
        neuville.setCar(neuvilleAsphalt);

        // ── 6. Race 2: Monte Carlo Rally (Asphalt) ────────────────────────────
        RallyRaceResult monteCarloResult =
                new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarloResult.recordResult(rovap,    1, 25);
        monteCarloResult.recordResult(neuville, 2, 18);
        monteCarloResult.recordResult(ogier,    3, 15);
        monteCarloResult.recordResult(tanak,    4, 12);
        manager.addRaceResult(monteCarloResult);

        // ── 7. Championship Standings ─────────────────────────────────────────
        List<Driver> standings =
                ChampionshipManager.getDriverStandings(manager.getDrivers());
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.printf("%d. %s (%s): %d points%n",
                    i + 1, d.getName(), d.getCountry(), d.getPoints());
        }

        // ── 8. Championship Leader ────────────────────────────────────────────
        Driver leader = ChampionshipManager.getLeadingDriver(manager.getDrivers());
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        if (leader != null) {
            System.out.printf("%s with %d points%n",
                    leader.getName(), leader.getPoints());
        }

        // ── 9. Championship Statistics ────────────────────────────────────────
        List<Driver> drivers = manager.getDrivers();
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: "   + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf(Locale.forLanguageTag("fi"),
                "Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(drivers));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(drivers));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.getTotalChampionshipPoints(drivers));

        // ── 10. Detailed Race Results ─────────────────────────────────────────
        System.out.println("\n===== RACE RESULTS =====");
        for (RaceResult rr : manager.getRaces()) {
            RallyRaceResult rallyRR = (RallyRaceResult) rr;
            System.out.printf("Race: %s (%s)%n",
                    rallyRR.getRaceName(), rallyRR.getLocation());
            List<Driver> finishOrder = rallyRR.getResults();
            for (int pos = 0; pos < finishOrder.size(); pos++) {
                Driver d = finishOrder.get(pos);
                System.out.printf("  Position %d: %s - %d points%n",
                        pos + 1, d.getName(), rallyRR.getDriverPoints(d));
            }
        }

        // ── 11. Car Performance Ratings ───────────────────────────────────────
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        // Use fresh demo cars with the same specs as the example output
        GravelCar  demoGravel  = new GravelCar ("Toyota", "GR Yaris Rally1", 275, 210.0);
        AsphaltCar demoAsphalt = new AsphaltCar("Toyota", "GR Yaris Rally1", 255, 235.0);
        System.out.printf("Gravel Car Performance:  %.1f%n",
                demoGravel.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n",
                demoAsphalt.calculatePerformance());
    }
}