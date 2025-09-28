package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject that notifies observers when weather changes.
 */
public class WeatherStation {
    private final List<Observer> observers = new ArrayList<>();
    private String weather;

    public void addObserver(Observer o) {
        if (o == null) return;
        if (!observers.contains(o)) observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void setWeather(String newWeather) {
        this.weather = newWeather;
        System.out.println("[WeatherStation] Weather changed to: " + newWeather);
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            try {
                o.update(weather);
            } catch (Exception e) {
                System.err.println("[WeatherStation] Failed to notify observer: " + e.getMessage());
            }
        }
    }
}
