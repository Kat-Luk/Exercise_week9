package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Maages the championship, drivers and race results
 * SOLID: singelton
 */
public class ChampionshipManager {
    private static ChampionshipManager instance = null;
    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    private ChampionshipManager(){
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();
    }

    /**
     * Returns the single instance of championshipmanager
     * Creates it if it doesnt exist
     * @return ChampionshipManager instance
     */
    public static ChampionshipManager getInstance(){
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Register driver into championship
     * adds +1 to static int totalDrivers
     */
    public void registerDriver(Driver driver){
        this.drivers.add(driver);
        totalDrivers++;
    }

    /**
     * Adds race result to championship
     * adds +1 to static int totalRaces
     */
    public void addRaceResult(RallyRaceResult result){
        this.races.add(result);
        totalRaces++;
    }

    /**
     * Returns drivers sorted by total championship points
     * @return sorted list of drivers
     */
    public List<Driver> getDriverStandings(){
        List<Driver> standings = new ArrayList<Driver>(drivers);

        Collections.sort(standings, Comparator.comparingInt(Driver::getPoints)); //second argument of sort() tells how to sort, Driver::getPoints means go to each Driver in the list and call getPoints() on it
        Collections.reverse(standings); //reverse the list so that the driver with the most points is at the top
        return standings;
    }

    public static Driver getLeadingDriver(){
        Driver leading = null;
        for (Driver driver : instance.drivers) { //need to use instance.drivers because this is static method and so cant access non-static fields and also cant use this
           if (leading == null) {
            leading = driver;
           }
            if (leading.getPoints() < driver.getPoints()) {
                leading = driver;
            }
        }
        return leading;
    }

    /**
     * Returns total points for all drivers in the championship
     * @return total championship points
     */
    public static int getTotalChampionshipPoints(){
        int totalPoints = 0;
        for (Driver driver : instance.drivers){
            totalPoints += driver.getPoints();
        }
        return totalPoints;
    }


    // I added getter for total races and drivers so i can use it in ChampionshipStatistics class
    public static int getTotalRaces(){
        return totalRaces;
    }

    public static int getTotalDrivers(){
        return totalDrivers;
    }

}
