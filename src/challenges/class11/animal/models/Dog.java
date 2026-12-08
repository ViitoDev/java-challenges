package challenges.class11.animal.models;

public class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof woof!");
    }

    public void wagTail() {
        System.out.println("The dog wagged its tail.");
    }
}
