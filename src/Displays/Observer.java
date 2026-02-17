package Displays;

import WeatherData.WeatherData;

public interface Observer {

	public void update(WeatherData weatherData);

	
}
