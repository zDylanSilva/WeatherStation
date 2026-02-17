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
        // Al recibir la notificación, simplemente llamamos al método display
        // No necesitamos guardar los datos en variables locales
        if (weatherData instanceof WeatherData) {
            display();
        }
    }

    @Override
    public void display() {
        // Accedemos directamente a los getters del objeto weatherData
        System.out.println("--- Current Conditions ---");
        System.out.println("Temperature: " + weatherData.getTemperature() + "°C");
        System.out.println("Humidity: " + weatherData.getHumidity() + "%");
        System.out.println("Pressure: " + weatherData.getPressure()+ " hPa");
        System.out.println("---------------------------");
    }
}
