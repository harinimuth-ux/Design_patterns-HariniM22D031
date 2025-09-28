package petfactory;

/**
 * Concrete Product: Dog
 */
public class Dog implements Pet {
    @Override
    public void speak() {
        System.out.println("Dog says: Woof Woof!");
    }
}
