package main;

/**
 * Main class
 * SOLID principles
 */
public class RallyChampionship {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        //Create cars
        RallyCar car1 = new GravelCar("Citroen", "DS3 WRC", 300, 85);
        RallyCar car2 = new GravelCar("Ford", "Fiesta", 220, 90);
        RallyCar car3 = new AsphaltCar("Volkswagen", "Polo", 250, 80);
        RallyCar car4 = new AsphaltCar("Hyundai", "i20", 240, 75);
        //Create drivers
        Driver driver1 = new Driver("Sébastien Bourdais", "France", car1);
        Driver driver2 = new Driver("Jari-Matti Latvala", "Finland", car2);
        Driver driver3 = new Driver("Thierry Neuville", "Belgium", car3);
        Driver driver4 = new Driver("Kevin Meeussen", "Netherlands", car4);
        //Register drivers into championshipmanager
        manager.registerDriver(driver1);
        manager.registerDriver(driver2);
        manager.registerDriver(driver3);
        manager.registerDriver(driver4);
        //Simulate races
        RallyRaceResult race1 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        //Record results
        race1.recordResult(driver1, 4, 11);
        race1.recordResult(driver2, 1, 18);
        race1.recordResult(driver3, 2, 15);
        race1.recordResult(driver4, 3, 12);
        manager.addRaceResult(race1);
        //Change cars
        driver1.setCar(car3);
        driver2.setCar(car4);
        driver3.setCar(car1);
        driver4.setCar(car2);
        //Race 2
        RallyRaceResult race2 = new RallyRaceResult("Rally Sweden", "Sweden");
        //Record results
        race2.recordResult(driver1, 2, 15);
        race2.recordResult(driver2, 3, 12);
        race2.recordResult(driver3, 1, 18);
        race2.recordResult(driver4, 4, 11);
        manager.addRaceResult(race2);
        //Print drivers results
        int index = 1;
        for (Driver driver : manager.getDriverStandings()){
            System.out.println(index + ". " + driver.getName() + "(" + driver.getCountry() + ") : " + driver.getPoints() + " points");
            index++;
        }
        //Print champtionship leader
        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        System.out.println(manager.getLeadingDriver().getName() + " with " + manager.getLeadingDriver().getPoints() + " points");
        //Print championship stats
        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total drivers: "+ChampionshipStatistics.getTotalDriversRegistered());
        System.out.println("Total races: "+ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points per driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDriverStandings()));
        System.out.println("Most successful country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDriverStandings()));
        System.out.println("Total championship points: " + ChampionshipManager.getTotalChampionshipPoints());
        //Print race results
        System.out.println();
        System.out.println("===== RACE RESULTS =====");
        System.out.println("Race: " + race1.getRaceName() + "(" + race1.getLocation() + ")");
        int position = 1;
        for (Driver driver : race1.getResults()){
            System.out.println("Position "+ position + ": "+ driver.getName() + " : " + race1.getDriverPoints(driver) + " points");
            position++;
        };
        System.out.println();
        System.out.println("Race: " + race2.getRaceName() + "(" + race2.getLocation() + ")");
        position = 1;
        for (Driver driver : race2.getResults()){
            System.out.println("Position " + position + ": "+driver.getName() + " : " + race2.getDriverPoints(driver) + " points");
            position++;
        }
        //car performance
        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        double ratingGravel = 0;
        double ratingAsphalt = 0;
        for (Driver driver : manager.getDriverStandings()){
            if (driver.getCar() instanceof GravelCar) {
                ratingGravel = driver.getCar().calculatePerformance();
            } else if (driver.getCar() instanceof AsphaltCar) {
                ratingAsphalt = driver.getCar().calculatePerformance();
            }
        }
        System.out.println("Gravel Car Performance Rating: " + ratingGravel);
        System.out.println("Asphalt Car Performance Rating: " + ratingAsphalt);
        System.out.println();
    }

}
