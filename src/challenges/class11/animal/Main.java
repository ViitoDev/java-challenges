package challenges.class11.animal;

import challenges.class11.animal.models.Animal;
import challenges.class11.animal.models.Dog;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();

        // Upcasting: Dog -> Animal
        Animal animal = (Animal) dog;
        animal.makeSound();

        // Downcasting with instanceof check: Animal -> Dog
        if (animal instanceof Dog checkedDog) {
            checkedDog.wagTail();
        } else {
            System.out.println("This animal is not a dog.");
        }
    }
}
