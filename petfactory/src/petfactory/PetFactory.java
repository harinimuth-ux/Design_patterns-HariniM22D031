package petfactory;

/**
 * Factory class to create pets.
 */
public class PetFactory {
    public Pet createPet(String type) {
        if (type == null) return null;
        switch (type.toLowerCase()) {
            case "dog": return new Dog();
            case "cat": return new Cat();
            default:
                throw new IllegalArgumentException("Unknown pet type: " + type);
        }
    }
}
