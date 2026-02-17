# Weather System (Observer Pattern)

This project implements a weather monitoring system using the **Observer Design Pattern**. The system consists of a central data source (`WeatherData`) that notifies multiple display elements whenever a measurement change occurs.

## Project Structure

The application is divided into two main packages to ensure a clean separation of concerns:

* **`WeatherData`**: Contains the `Subject` interface and the `WeatherData` class, which manages the application state.
* **`Displays`**: Contains the `Observer` and `DisplayElement` interfaces, along with various concrete display implementations.
* **`Test`**: Contains the `WeatherStation` class which acts as a main.

  
## Additional Displays 
Any programmer can create a class which implements both interfaces contained in the `Displays` package and then calling it to the main class,
as an example a new Display was created called `PressureDisplay` that as its name suggests, shows only the pressure registered. 


## Challenge (Heat Index)

The `HeatIndexDisplay` contains the main challenge proposed which is to create a heat index that uses the given formula from the spreadsheets

* **C1**: -8.78469475556
* **C2**: 1.61139411
* **C3**: 2.33854883889
* **C7**: 2.211732 * 10⁻³
* **C8**: 7.2546 * 10⁻⁴
* **C9**: -3.582 * 10⁻⁶

## How to Run

1. Compile all files within the `WeatherData` and `Displays` packages.
2. Run the `WeatherStation` main class located in the `Test` package.
3. Observe the console output as the subject notifies all registered displays of simulated weather changes.
