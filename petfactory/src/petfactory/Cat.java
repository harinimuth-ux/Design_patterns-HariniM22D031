package petfactory;

/**
 * Concrete Product: Cat
 */
public class Cat implements Pet {
    @Override
    public void speak() {
        System.out.println("Cat says: Meow Meow!");
    }
}
