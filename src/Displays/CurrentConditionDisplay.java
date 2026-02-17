package Displays;

import WeatherData.WeatherData;

public class CurrentConditionDisplay implements Observer, DisplayElement {
    private WeatherData weatherData; 

    public CurrentConditionDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this); //Automatically make an observer
    }

    @Override
    public void update(WeatherData weatherData) {
        if (weatherData instanceof WeatherData) {
            display();
        }
    }

    @Override
    public void display() {
        System.out.println("--- Current Conditions ---");
        System.out.println("Temperature: " + weatherData.getTemperature() + "°C");
        System.out.println("Humidity: " + weatherData.getHumidity() + "%");
        System.out.println("Pressure: " + weatherData.getPressure()+ " hPa");
        System.out.println("---------------------------");
    }
}
