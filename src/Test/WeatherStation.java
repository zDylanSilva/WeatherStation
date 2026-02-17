package Test;

import Displays.*;
import WeatherData.WeatherData;

public class WeatherStation {
    public static void main(String[] args) {
        // Initialize the central data source
        WeatherData weatherData = new WeatherData();

        /*Create observers that automatically subscribe to the subject
          As an additional note if any of these instances are removed
          they will not be displayed since the builder won't register them as observers
         */
        new CurrentConditionDisplay(weatherData);
        new StatisticsDisplay(weatherData);
        new ForecastDisplay(weatherData);
        new HeatIndexDisplay(weatherData);
        new PressureDisplay(weatherData);

        // Simulate environmental data changes to trigger notifications
        System.out.println("=== Weather Station Simulation ===");
        
        System.out.println("\n--- First update ---");
        weatherData.setMeasurements(26.6, 65.0, 1013.1);

        System.out.println("\n--- Second update ---");
        weatherData.setMeasurements(28.0, 70.0, 1012.5);

        System.out.println("\n--- Third update ---");
        weatherData.setMeasurements(22.2, 90.0, 998.0);
    }
}
