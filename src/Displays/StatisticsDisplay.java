package Displays;

import WeatherData.WeatherData;

public class StatisticsDisplay implements Observer, DisplayElement {
    private double maxTemp = 0.0;
    private double minTemp = 200.0; // Initial value for a starting comparation
    private double tempSum = 0.0;
    private int numReadings;
    private WeatherData weatherData; // Subject reference

    public StatisticsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        if (weatherData instanceof WeatherData) {
            WeatherData data = (WeatherData) weatherData;
            double temp = data.getTemperature();
            
            tempSum += temp;
            numReadings++;

            if (temp > maxTemp) {
                maxTemp = temp;
            }
 
            if (temp < minTemp) {
                minTemp = temp;
            }

            display();
        }
    }

    @Override
    public void display() {
        System.out.println("Weather statistics:");
        System.out.println("Average/max/min: " + (tempSum / numReadings) + "/" + maxTemp + "/" + minTemp);
        System.out.println("---");
    }
}
