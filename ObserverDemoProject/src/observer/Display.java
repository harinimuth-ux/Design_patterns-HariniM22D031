package observer;

/**
 * A simple display that implements Observer.
 */
public class Display implements Observer {
    private final String name;

    public Display(String name) {
        this.name = name;
    }

    @Override
    public void update(String weather) {
        System.out.println(name + " shows: " + weather);
    }
}
