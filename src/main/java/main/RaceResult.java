package main;

import java.util.List;

/**
 * Interface for recording and geting results
 * SOLID: interface segregation
 */
public interface RaceResult {
    public void recordResult(Driver driver, int position, int points);
    public int getDriverPoints(Driver driver);
    public List<Driver> getResults();
}
