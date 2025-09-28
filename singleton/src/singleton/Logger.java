package singleton;

/**
 * Singleton Logger class - only one instance exists.
 */
public class Logger {
    private static Logger instance;

    private Logger() {
        // private constructor prevents instantiation
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
