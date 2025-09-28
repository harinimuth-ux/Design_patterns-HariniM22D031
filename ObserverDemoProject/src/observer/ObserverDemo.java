package observer;

/**
 * Demo runner for the Observer pattern.
 */
public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Display d1 = new Display("Display1");
        Display d2 = new Display("Display2");

        station.addObserver(d1);
        station.addObserver(d2);

        station.setWeather("Sunny");
        station.setWeather("Rainy");

        // Demonstrate removing an observer
        station.removeObserver(d2);
        station.setWeather("Cloudy");
    }
}
