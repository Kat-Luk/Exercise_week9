package main;

/**
 * Abstract class for all rally cars
 * SOLID principles: single responsibility, open/closed principle
 */
public abstract class RallyCar {
    String make;
    String model;
    int horsepower;
    
    public RallyCar(String make, String model, int horsepower){
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    public int getHorsepower(){
        return this.horsepower;
    }

    /**
     * Calculates performance based on car type and downforce or suspension travel.
     * @return performance rating as double
     */
    abstract double calculatePerformance();
    }
