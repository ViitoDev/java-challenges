package challenges.class12;

import challenges.class12.models.Title;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Exercise 1
        ArrayList<Integer> numberList = new ArrayList<>();
        numberList.add(3);
        numberList.add(1);
        numberList.add(2);
        Collections.sort(numberList);
        System.out.println("Organized list: " + numberList);

        // Exercise 2 & 3
        ArrayList<Title> titleList = new ArrayList<>();
        titleList.add(new Title("Banana"));
        titleList.add(new Title("Apple"));
        titleList.add(new Title("Cherry"));
        Collections.sort(titleList);
        System.out.println("Sorted titles: " + titleList);

        // Exercise 4 & 5
        List<String> arrayListExample = new ArrayList<>();
        arrayListExample.add("One");
        arrayListExample.add("Two");
        arrayListExample.add("Three");
        System.out.println("ArrayList: " + arrayListExample);

        List<String> linkedListExample = new LinkedList<>();
        linkedListExample.add("One");
        linkedListExample.add("Two");
        linkedListExample.add("Three");
        System.out.println("LinkedList: " + linkedListExample);
    }
}
