package challenges.class9;

import challenges.class9.models.Person;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> personList = new ArrayList<>();

        Person person1 = new Person();
        person1.setName("Annelise");
        person1.setAge(18);

        Person person2 = new Person();
        person2.setName("Victor");
        person2.setAge(21);

        Person person3 = new Person();
        person3.setName("Carlos");
        person3.setAge(25);

        personList.add(person1);
        personList.add(person2);
        personList.add(person3);
        System.out.println("Size: " + personList.size());
        System.out.println(personList.get(0));
        System.out.println(personList);
    }
}
