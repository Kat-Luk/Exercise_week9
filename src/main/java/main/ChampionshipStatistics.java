package main;

import java.util.List;

/**
 * Class providing static methods for statistics
 * All methods are static because this class does only calculations
 */
public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver(List<Driver> drivers){
        double result = 0;
        for (Driver driver : drivers){
            result += driver.getPoints();
        }
        return result / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers){
        String result = "";
        int mostPoints = 0;
        for (Driver driver : drivers){
            if (driver.getPoints() > mostPoints){
                mostPoints = driver.getPoints();
                result = driver.getCountry();
            }
        }
        return result;
    }

    public static int getTotalRacesHeld(){
        return ChampionshipManager.getTotalRaces();
    }

    public static int getTotalDriversRegistered(){
        return ChampionshipManager.getTotalDrivers();
    }

}
