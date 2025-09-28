package singleton;

/**
 * Demo application for Singleton Logger.
 */
public class SingletonDemo {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Application started");
        logger2.log("Performing some tasks");

        System.out.println("logger1 == logger2 ? " + (logger1 == logger2));
    }
}
