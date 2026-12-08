package challenges.class11.letter;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");

        for (String item : list){
            System.out.println("Letter: " + item);
        }
    }
}