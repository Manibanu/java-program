package oops;

import java.util.ArrayList;

public class diff_betw_capacityandsize {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(10);

        System.out.println("Size before adding elements: " + list.size());

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Size after adding elements: " + list.size());

        System.out.println("Elements: " + list);
    }
}