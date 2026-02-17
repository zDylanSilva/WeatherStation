package Displays;

import WeatherData.WeatherData;

public class ForecastDisplay implements Observer, DisplayElement {
    private double currentPressure = 29.92; // StandardPressure as a starting point
    private double lastPressure;
    private WeatherData weatherData;

    public ForecastDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        if (weatherData instanceof WeatherData) {
            // Saving the last instance of pressure into another variable
            lastPressure = currentPressure;
            currentPressure = ((WeatherData) weatherData).getPressure();
            display();
        }
    }

    @Override
    public void display() {
        System.out.print("Forecast\n");
        if (currentPressure > lastPressure) {
            System.out.println("¡Getting better! Skies are clearer than ever.");
        } else if (currentPressure == lastPressure) {
            System.out.println("No change at all. Just the everyday weather.");
        } else if (currentPressure < lastPressure) {
            System.out.println("Caution: Cool and probably stormy weather.");
        }
        System.out.println("---------------------------");
    }
}
