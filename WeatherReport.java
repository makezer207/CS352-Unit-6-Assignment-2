import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;
import java.util.Comparator;

/**
 * Mitchell Kezer
 * CS 352 Unit 6 Assignment 2
 * 29 November 2026
 */

public class WeatherReport {

    private ArrayList<WeatherData> reports;

    public WeatherReport() {
        reports = new ArrayList<WeatherData>();

        reports.add(new WeatherData("Alabama", 0.00));      // Birmingham
        reports.add(new WeatherData("Alaska", 0.01));       // Anchorage
        reports.add(new WeatherData("Arizona", 0.00));      // Douglas Bisbee
        reports.add(new WeatherData("Arkansas", 0.00));     // Fort Smith
        reports.add(new WeatherData("California", 0.00));  // Concord
        reports.add(new WeatherData("Colorado", 0.00));     // Craig
        reports.add(new WeatherData("Connecticut", 0.00));  // Bridgeport
        reports.add(new WeatherData("Delaware", 0.00));     // Wilmington
        reports.add(new WeatherData("Florida", 0.75));      // Daytona Beach
        reports.add(new WeatherData("Georgia", 0.66));      // Alma
    
    }
}
/*
 * Comparator to sort by the city stored in a WeatherData object
 */
class SortByCity implements Comparator<WeatherData> {
    // Used for sorting in ascending order of City
    public int compare(WeatherData t1, WeatherData t2)
    {
        return t1.getState().compareTo(t2.getState());
    }
}

/*
 * Comparator to sort by the high temperature stored in a Temperature object
 */
class SortByHigh implements Comparator<Temperature> {
    // Used for sorting in ascending order of high temperature
    public int compare(Temperature t1, Temperature t2)
    {
        return t1.getHigh() - t2.getHigh();
    }
}