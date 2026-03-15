package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implements RaceResult interface to represent one rally race
 */
public class RallyRaceResult implements RaceResult{
    private String raceName;
    private String location;
    private Map<Driver, Integer> results = new HashMap<>();
    
    public RallyRaceResult(String raceName, String location){
        this.raceName = raceName;
        this.location = location;
    }

    public String getRaceName(){
        return this.raceName;
    }

    public String getLocation(){
        return this.location;
    }

    public void recordResult(Driver driver, int position, int points){ //note to myself, position is not used in this implementation
        driver.addPoints(points);
        results.put(driver, points); //note to myself, should Int be points or position? decided on points so getResults can return points for drivers, also if they ment position by int, they would put it first in hashmap... i think.
    }

    /**
     * Returns points for specific driver in this race
     * @return points for the driver in specific race
     */
    public int getDriverPoints(Driver driver){
        return results.get(driver);
    }

    /**
     * Returns drivers sorted by poits
     * @return sorted list of drivers
     */
    public List<Driver> getResults(){
        List<Driver> DriverResults = new ArrayList<Driver>(results.keySet());
        DriverResults.sort(Comparator.comparingInt(results::get).reversed());
        return DriverResults;
    }
}
