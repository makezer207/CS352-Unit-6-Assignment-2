import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
// import java.util.Collections;
// import java.util.Random;
import java.util.Scanner;
// import java.util.Comparator;
import java.util.TreeMap;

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

    public WeatherReport(String fileName) throws FileNotFoundException {
        reports = new ArrayList<WeatherData>();

        Scanner input = new Scanner(new File(fileName));

        if (input.hasNextLine()) {
            input.nextLine(); // Skip the header row
        }

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }
        

        String[] fields = line.split(",");

        String state = fields[10].trim();
        double precipitation = Double.parseDouble(fields[8].trim());

        reports.add(new WeatherData(state, precipitation));
        }
        
        input.close();
    }

    public ArrayList<WeatherData> computeByList() {
        ArrayList<WeatherData> averagePrecipitation = new ArrayList<WeatherData>();
        ArrayList<Integer> stateCounts = new ArrayList<Integer>();

        for (WeatherData report : reports) {
            int index = 0;

            while (index < averagePrecipitation.size() && !averagePrecipitation.get(index).getState().equals(report.getState())) {
                index++;
            }

            if (index == averagePrecipitation.size()) {
                averagePrecipitation.add(new WeatherData(report.getState(), report.getPrecipitation()));
                stateCounts.add(1);
            } 
            else {
                WeatherData stateData = averagePrecipitation.get(index);
                stateData.setPrecipitation(stateData.getPrecipitation() + report.getPrecipitation());
                stateCounts.set(index, stateCounts.get(index) + 1);
            }
        }

        for (int i = 0; i < averagePrecipitation.size(); i++) {
            WeatherData stateData = averagePrecipitation.get(i);
            double average = stateData.getPrecipitation() / stateCounts.get(i);
            stateData.setPrecipitation(average);
        }

        return averagePrecipitation;
    }

    public TreeMap<String, WeatherData> computeByTree() {
        TreeMap<String, WeatherData> averagePrecipitation = new TreeMap<String, WeatherData>();
        TreeMap<String, Integer> stateCounts = new TreeMap<String, Integer>();

        for (WeatherData report : reports) {
            String state = report.getState();
            
            if (!averagePrecipitation.containsKey(state)) {
                averagePrecipitation.put(state, new WeatherData(state, report.getPrecipitation()));
                stateCounts.put(state, 1);
            }
            else {
                WeatherData stateData = averagePrecipitation.get(state);
                stateData.setPrecipitation(stateData.getPrecipitation() + report.getPrecipitation());
                stateCounts.put(state, stateCounts.get(state) + 1);
            }
        }

        for (String state : averagePrecipitation.keySet()) {
            WeatherData stateData = averagePrecipitation.get(state);
            double average = stateData.getPrecipitation() / stateCounts.get(state);
            stateData.setPrecipitation(average);
        }

        return averagePrecipitation; 
    }
}