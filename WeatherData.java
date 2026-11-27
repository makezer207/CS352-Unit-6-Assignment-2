/**
 * Mitchell Kezer
 * CS 352 Unit 6 Assignment 2
 * 29 November 2026
 */

public class WeatherData {
    private String state;
    private double precipitation;

    public WeatherData(String state, double precipitation) {
        this.state = state;
        this.precipitation = precipitation;
    }

    public String getState() {
        return state;
    }

    public double getPrecipitation() {
        return precipitation;
    }

    public void setPrecipitation(double precipitation) {
        this.precipitation = precipitation;
    }
	
	/* Add appropriate instance attributes, constructors, and accessor/mutator methods */
}