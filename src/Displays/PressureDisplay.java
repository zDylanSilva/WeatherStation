package Displays;

import WeatherData.WeatherData;

public class PressureDisplay implements Observer, DisplayElement {
    private WeatherData weatherData;

    public PressureDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        if (weatherData instanceof WeatherData) 
            display();
        
    }

    @Override
    public void display() {
        System.out.println("--- Barometric pressure ---");
        System.out.println("Current pressure: " + weatherData.getPressure() + " hPa");
        System.out.println("--------------------------------");
    }
}