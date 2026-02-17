package Displays;

import WeatherData.Subject;
import WeatherData.WeatherData;

public class HeatIndexDisplay implements Observer, DisplayElement {
    // Constant list, it goes here so if they ever change theres no need to touch the code
    private static final double C1 = -8.78469475556;
    private static final double C2 = 1.61139411;
    private static final double C3 = 2.33854883889;
    private static final double C4 = -0.14611605;
    private static final double C5 = -0.012308094;
    private static final double C6 = -0.0164248277778;
    private static final double C7 = 0.002211732;
    private static final double C8 = 0.00072546;
    private static final double C9 = -0.000003582;

    private double heatIndex = 0.0;
    private WeatherData weatherData;

    public HeatIndexDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        if (weatherData instanceof WeatherData) {
            WeatherData data = (WeatherData) weatherData;
            double t = data.getTemperature();
            double r = data.getHumidity();
            
            this.heatIndex = computeHeatIndex(t, r);
            display();
        }
    }

    private double computeHeatIndex(double t, double r) {
        // Pretty much the formula
        return C1 + (C2 * t) + (C3 * r) + (C4 * t * r) + 
               (C5 * t * t) + (C6 * r * r) + (C7 * t * t * r) + 
               (C8 * t * r * r) + (C9 * t * t * r * r);
    }

    @Override
    public void display() {
        System.out.printf("--- Heat Index ---\n");
        System.out.printf("Index: %.4f °C\n", heatIndex);
        System.out.println("-----------------------");
    }
}