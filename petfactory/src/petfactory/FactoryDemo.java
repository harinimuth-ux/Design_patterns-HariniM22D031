package petfactory;

/**
 * Demo application for Factory Method pattern.
 */
public class FactoryDemo {
    public static void main(String[] args) {
        PetFactory factory = new PetFactory();

        Pet dog = factory.createPet("dog");
        Pet cat = factory.createPet("cat");

        dog.speak();
        cat.speak();

        // Handling invalid input
        try {
            factory.createPet("rabbit").speak();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
