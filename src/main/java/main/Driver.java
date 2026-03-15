package main;

/**
 * Represents a driver in championship
 * SOLID: dependency injection to assign car to driver
 */
public class Driver {
    private String name;
    private String country;
    private int points;
    private RallyCar car;

    public Driver(String name, String country, RallyCar car){
        this.name = name;
        this.country = country;
        this.car = car;
    }

    /*Getters */
    public String getName(){
        return this.name;
    }
    
    public String getCountry(){
        return this.country;
    }

    public int getPoints(){
        return this.points;
    }

    public RallyCar getCar(){
        return this.car;
    }

    //Setter
    public void setCar(RallyCar car){
        this.car = car;
    }

    //Add points method
    public void addPoints(int points){
        this.points += points;
    }
}
